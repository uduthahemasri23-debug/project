import java.io.*;
import java.util.*;

public class LibraryManagementSystem {

    // Book class
    static class Book implements Serializable {
        private static final long serialVersionUID = 1L;

        private int id;
        private String title;
        private String author;
        private boolean isIssued;

        public Book(int id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
            this.isIssued = false;
        }

        public int getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }

        public boolean isIssued() {
            return isIssued;
        }

        public void setIssued(boolean issued) {
            this.isIssued = issued;
        }

        @Override
        public String toString() {
            return "Book [ID=" + id + ", Title=" + title + ", Author=" + author + ", Issued=" + isIssued + "]";
        }
    }

    // Library class
    static class Library {
        private List<Book> books;
        private static final String FILE_NAME = "library.dat";

        public Library() {
            books = new ArrayList<>();
            loadFromFile();
        }

        public void addBook(Book book) {
            books.add(book);
            System.out.println("Book added successfully!");
        }

        public void removeBook(int id) {
            Book bookToRemove = null;
            for (Book book : books) {
                if (book.getId() == id) {
                    bookToRemove = book;
                    break;
                }
            }
            if (bookToRemove != null) {
                books.remove(bookToRemove);
                System.out.println("Book removed successfully!");
            } else {
                System.out.println("Book not found with ID: " + id);
            }
        }

        public Book searchByTitle(String title) {
            for (Book book : books) {
                if (book.getTitle().equalsIgnoreCase(title)) {
                    return book;
                }
            }
            return null;
        }

        public List<Book> searchByAuthor(String author) {
            List<Book> result = new ArrayList<>();
            for (Book book : books) {
                if (book.getAuthor().equalsIgnoreCase(author)) {
                    result.add(book);
                }
            }
            return result;
        }

        public boolean issueBook(int id) {
            for (Book book : books) {
                if (book.getId() == id) {
                    if (!book.isIssued()) {
                        book.setIssued(true);
                        System.out.println("Book issued successfully!");
                        return true;
                    } else {
                        System.out.println("Book is already issued.");
                        return false;
                    }
                }
            }
            System.out.println("Book not found.");
            return false;
        }

        public boolean returnBook(int id) {
            for (Book book : books) {
                if (book.getId() == id) {
                    if (book.isIssued()) {
                        book.setIssued(false);
                        System.out.println("Book returned successfully!");
                        return true;
                    } else {
                        System.out.println("Book was not issued.");
                        return false;
                    }
                }
            }
            System.out.println("Book not found.");
            return false;
        }

        public void displayAllBooks() {
            if (books.isEmpty()) {
                System.out.println("No books in the library.");
                return;
            }
            for (Book book : books) {
                System.out.println(book);
            }
        }

        public void sortByTitle() {
            books.sort(Comparator.comparing(Book::getTitle, String.CASE_INSENSITIVE_ORDER));
            System.out.println("Books sorted by title.");
        }

        public void sortByAuthor() {
            books.sort(Comparator.comparing(Book::getAuthor, String.CASE_INSENSITIVE_ORDER));
            System.out.println("Books sorted by author.");
        }

        public void saveToFile() {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
                oos.writeObject(books);
                System.out.println("Library saved to file.");
            } catch (IOException e) {
                System.out.println("Error saving library: " + e.getMessage());
            }
        }

        @SuppressWarnings("unchecked")
        public void loadFromFile() {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                return; // No file yet, start fresh
            }
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
                books = (List<Book>) ois.readObject();
                System.out.println("Library loaded from file.");
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Error loading library: " + e.getMessage());
            }
        }
    }

    // Main method & menu
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();
        int choice;

        do {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book by Title");
            System.out.println("4. Search Book by Author");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Display All Books");
            System.out.println("8. Sort Books by Title");
            System.out.println("9. Sort Books by Author");
            System.out.println("10. Save Library");
            System.out.println("11. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine(); // consume newline
                    System.out.print("Enter Book Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Book Author: ");
                    String author = scanner.nextLine();
                    Book book = new Book(id, title, author);
                    library.addBook(book);
                    break;

                case 2:
                    System.out.print("Enter Book ID to remove: ");
                    int removeId = scanner.nextInt();
                    library.removeBook(removeId);
                    break;

                case 3:
                    System.out.print("Enter Book Title to search: ");
                    String searchTitle = scanner.nextLine();
                    Book foundBook = library.searchByTitle(searchTitle);
                    if (foundBook != null) {
                        System.out.println("Book found: " + foundBook);
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Author to search: ");
                    String searchAuthor = scanner.nextLine();
                    List<Book> foundBooks = library.searchByAuthor(searchAuthor);
                    if (foundBooks.isEmpty()) {
                        System.out.println("No books found by author: " + searchAuthor);
                    } else {
                        System.out.println("Books by " + searchAuthor + ":");
                        for (Book b : foundBooks) {
                            System.out.println(b);
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter Book ID to issue: ");
                    int issueId = scanner.nextInt();
                    library.issueBook(issueId);
                    break;

                case 6:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = scanner.nextInt();
                    library.returnBook(returnId);
                    break;

                case 7:
                    library.displayAllBooks();
                    break;

                case 8:
                    library.sortByTitle();
                    break;

                case 9:
                    library.sortByAuthor();
                    break;

                case 10:
                    library.saveToFile();
                    break;

                case 11:
                    library.saveToFile();
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 11);

        scanner.close();
    }
}