import java.util.*;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class SinglyLinkedList {
    Node head = null;

    public void insertAtBeg(int data) {
        Node newNode = new Node(data);
        if (head == null)
            head = newNode;
        else {
            Node temp = head;
            head = newNode;
            head.next = temp;
        }
    }

    public void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }

    }

    public void display() {
        Node temp = head;
        if (temp == null) {
            System.out.println("List is empty!");
        }
        while (temp != null) {
            if (temp.next == null) {
                System.out.print(temp.data);
                break;
            }
            System.out.print(temp.data + "->");

            temp = temp.next;
        }
    }

    public void insertAtPos(int data, int pos) {
        Node newNode = new Node(data);
        if (head == null) {
            if (pos == 1) {
                head = newNode;
                System.out.println("Element entered successfully");
            } else {
                System.out.println("The list is empty, so the position should be 1 or anyother values are invalid");
            }
        } else {
            if (pos == 1) {
                insertAtBeg(data);
                System.out.println("Element entered successfully");
                return;
            }
            int count = 1;
            Node temp = head;
            while (count != pos - 1 && temp != null) {
                temp = temp.next;
                count++;
            }
            if (temp == null || count < pos - 1) {
                System.out.println("Position doesn't exist");
                return;
            }
            Node temp1 = temp.next;
            temp.next = newNode;
            newNode.next = temp1;
            System.out.println("Element entered successfully");
        }
    }

    public void deleteAtBeg() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        } else {
            head = head.next;
            return;
        }
    }

    public void deleteAtEnd() {
        if (head == null) {
            System.out.println("List is empty!");
        } else {
            Node temp = head;
            Node prev = head;
            if (temp.next == null){
                head = null;
                return;
            }
            while (temp.next != null) {
                prev = temp;
                temp = temp.next;
            }
            prev.next = null;
        }
    }

    public void listLength() {
        Node temp = head;
        if(head == null) {
            System.out.println("List is empty!\n size: 0");
            return;
        }
        int count = 0;
        while (temp != null) {
            temp = temp.next;
            count++;
        }
        System.out.println("Size of the list: "+count);
    }
    public void deleteAtPos(int pos){
        if(head == null){
            System.out.println("List is empty!");
            return;
        }
        if(pos == 1){
            head = head.next;
            System.out.println("Element deleted successfully");
            return;
        }
        int count = 1;
        Node temp = head;
        while(count!=pos-1 && temp!=null){
            temp = temp.next;
            count++;
        }
        if(temp == null || temp.next == null){
            System.out.println("Position doesnt exist!");
            return ;
        }
        temp.next = temp.next.next;
        
    }
    public void searchElement(int element){
        if(head == null){
            System.out.println("List is empty!");
            return;
        }
        Node temp = head;
        int pos = 1;
        while(temp!=null && temp.data != element){
            temp = temp.next;
            pos++;
        }
        if(temp == null){
            System.out.println("Element doesnt found in the list");
            return;
        }
        System.out.println("The position of the element in the array is: "+pos);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        SinglyLinkedList obj = new SinglyLinkedList();
        do {

            System.out.println("\n1) Insert element at the beginning");
            System.out.println("2) Insert element at the end");
            System.out.println("3) Insert element at the given position");
            System.out.println("4) Delete element at the beginning");
            System.out.println("5) Delete element at the end");
            System.out.println("6) Delete element at the given position");
            System.out.println("7) Display list");
            System.out.println("8) Search an element");
            System.out.println("9) Length of the list");
            System.out.println("10) Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1: {
                    int data = 0;
                    System.out.print("Enter the data: ");
                    data = sc.nextInt();
                    obj.insertAtBeg(data);
                    System.out.println("Element entered successfully!");
                    break;
                }
                case 2: {
                    int data = 0;
                    System.out.print("Enter the data: ");
                    data = sc.nextInt();
                    obj.insertAtEnd(data);
                    System.out.println("Element entered successfully!");
                    break;
                }
                case 3: {
                    int data = 0, pos = 0;
                    System.out.print("Enter the element: ");
                    data = sc.nextInt();
                    System.out.print("Enter the position: ");
                    pos = sc.nextInt();
                    obj.insertAtPos(data, pos);
                    obj.display();
                    break;
                }
                case 4: {
                    obj.deleteAtBeg();
                    obj.display();
                    break;
                }
                case 5: {
                    obj.deleteAtEnd();
                    obj.display();
                    break;
                }
                case 6:{
                    System.out.println("Enter the position of the element to delete it: ");
                    int pos = sc.nextInt();
                    obj.deleteAtPos(pos);
                    break;
                }
                case 7: {
                    obj.display();
                    break;
                }
                case 8:{
                    System.out.print("Enter the element to search its position: ");
                    int element = sc.nextInt();
                    obj.searchElement(element);
                    break;
                }
                case 9: {
                    obj.listLength();
                    break;
                }
                case 10:{
                    break;
                }
                default:{
                    System.out.println("Enter number between 1 - 10");
                }
            }

        } while (choice != 10);
        sc.close();
    }
}
