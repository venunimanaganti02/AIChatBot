import java.util.Scanner;

public class ChatBot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("        AI CHATBOT");
        System.out.println("==================================");
        System.out.println("Type 'bye' to exit the chatbot.");

        while (true) {

            System.out.print("\nYou: ");
            String message = sc.nextLine();

            if (message.equalsIgnoreCase("hello")) {
                System.out.println("Bot: Hello! Welcome.");

            } else if (message.equalsIgnoreCase("hi")) {
                System.out.println("Bot: Hi! How can I help you?");

            } else if (message.equalsIgnoreCase("how are you")) {
                System.out.println("Bot: I am fine. Thanks for asking!");

            } else if (message.equalsIgnoreCase("what is java")) {
                System.out.println("Bot: Java is an object-oriented programming language.");

            } else if (message.equalsIgnoreCase("who are you")) {
                System.out.println("Bot: I am an AI ChatBot created using Java.");

            } else if (message.equalsIgnoreCase("thank you")) {
                System.out.println("Bot: You're welcome!");

            } else if (message.equalsIgnoreCase("bye")) {
                System.out.println("Bot: Goodbye! Have a nice day.");
                break;

            } else {
                System.out.println("Bot: Sorry, I don't understand that.");
            }
        }

        sc.close();
    }
}