import java.util.ArrayList;
import java.util.*;

public class Todolistproject1 {
    public static void main(String args []){
        Scanner sc=new Scanner(System.in);
        System.out.println("Welcome to your To-Do List!");
        ArrayList<String>List = new ArrayList<>();
        boolean istrue=true;
        while(istrue){
            System.out.println("-----MENU-----");
            System.out.println("1. Add a task");
            System.out.println("2. View tasks");
            System.out.println("3. Remove a task");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");
            int choice=sc.nextInt();
            sc.nextLine(); // Consume newline
            switch (choice) {
                case 1:
                    System.out.print("Enter the task to add: ");
                    String task = sc.nextLine();
                    List.add(task);
                    System.out.println("Task added.");
                    break;
                case 2:
                    System.out.println("Your tasks:");
                    for (int i = 0; i < List.size(); i++) {
                        System.out.println((i + 1) + ". " + List.get(i));
                    }
                    break;
                case 3:
                    System.out.print("Enter the task number to remove: ");
                    int taskToRemove = sc.nextInt();
                    if (taskToRemove > 0 && taskToRemove <= List.size()) {
                        List.remove(taskToRemove - 1);
                        System.out.println("Task removed.");
                    } else {
                        System.out.println("Invalid task number.");
                    }
                    break;
                case 4:
                    istrue = false;
                    System.out.println("Exiting the To-Do List. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose between 1 and 4.");
            }
    }
}
}
