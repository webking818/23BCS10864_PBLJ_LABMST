import java.util.HashMap;
import java.util.Scanner;

class EmployeeNotFoundException extends Exception {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}

class ProductNotFoundException extends Exception {
    public ProductNotFoundException(String message) {
        super(message);
    }
}

public class Main {
    private HashMap<Integer, String> employeeMap = new HashMap<>();
    private HashMap<String, Double> pMap = new HashMap<>();
    private Scanner sc = new Scanner(System.in);

    public void addEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        employeeMap.put(id, name);
        System.out.println("Employee added.");
    }

    public void getEmployeeName() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        try {
            if (!employeeMap.containsKey(id)) {
                throw new EmployeeNotFoundException("Error: Employee ID not found!");
            }
            System.out.println("Employee Name: " + employeeMap.get(id));
        } catch (EmployeeNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    public void displayEmployees() {
        if (employeeMap.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            System.out.println("Employee Map: " + employeeMap);
        }
    }

    public void addProduct() {
        System.out.print("Enter Product ID: ");
        String pid = sc.next();
        System.out.print("Enter Product Price: ");
        double price = sc.nextDouble();
        pMap.put(pid, price);
        System.out.println("Product added.");
    }

    public void applyDiscount() {
        System.out.print("Enter Product ID: ");
        String id = sc.next();
        System.out.print("Enter Discount Percentage: ");
        double percent = sc.nextDouble();
        try {
            if (!pMap.containsKey(id)) {
                throw new ProductNotFoundException("Error: Product ID not found!");
            }
            if (percent < 0 || percent > 100) {
                throw new IllegalArgumentException("Error: Discount percentage must be between 0 and 100!");
            }
            double cost = pMap.get(id);
            double sell = cost - (cost * percent / 100);
            pMap.put(id, sell);
            System.out.println("New price " + id + ": " + sell);
        } catch (ProductNotFoundException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public void displayProducts() {
        if (pMap.isEmpty()) {
            System.out.println("No products found.");
        } else {
            System.out.println("Products: " + pMap);
        }
    }

    public void menu() {
        while (true) {
            System.out.println("1. Add Employee");
            System.out.println("2. Get Employee by ID");
            System.out.println("3. Display All Employees");
            System.out.println("4. Add Product");
            System.out.println("5. Apply Discount to Product");
            System.out.println("6. Display All Products");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 :
                    addEmployee();
                    break;
                case 2 :
                    getEmployeeName();
                    break;
                case 3 :
                    displayEmployees();
                    break;
                case 4 :
                    addProduct();
                    break;
                case 5 :
                    applyDiscount();
                    break;
                case 6 :
                    displayProducts();
                    break;
                case 7 : {
                    System.out.println("Exiting...");
                    return;
                }
                default : System.out.println("Invalid choice!");
            }
        }
    }

    public static void main(String[] args) {
        new Main().menu();
    }
}



