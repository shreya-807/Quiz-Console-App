import java.util.Scanner;
public class QuestionService {
    Questions[] questions= new Questions[5];
String userAnswer[]= new String[5];
    public QuestionService(){
       questions[0] = new Questions(1, "What is the capital of France?", "Berlin", "Madrid", "Paris", "Rome", "Paris");
       questions[1] = new Questions(2, "What is the largest planet in our solar system?", "Earth", "Jupiter", "Mars", "Saturn", "Jupiter");
       questions[2] = new Questions(3, "Who wrote 'To Kill a Mockingbird'?", "Harper Lee", "Mark Twain", "Ernest Hemingway", "F. Scott Fitzgerald", "Harper Lee");
       questions[3] = new Questions(4, "What is the chemical symbol for gold?", "Au", "Ag", "Fe", "Pb", "Au");
       questions[4] = new Questions(5, "Which country hosted the 2016 Summer Olympics?", "China", "Brazil", "United Kingdom", "Russia", "Brazil");
        }

public void playQuiz(){   
    System.out.println("Welcome to the Quiz! Please answer the following questions:\n");
    int i=0;
   for(Questions q : questions) {
    
       System.out.println("Question number: " + q.getId());
       System.out.println("Question: " + q.getQuestion());
       System.out.println("1. " + q.getOpt1());
       System.out.println("2. " + q.getOpt2());
       System.out.println("3. " + q.getOpt3());
       System.out.println("4. " + q.getOpt4());

       Scanner sc = new Scanner(System.in);
         System.out.print("Enter your answer (1-4): ");
          userAnswer[i] = sc.nextLine();
          i++;
}

}
public void printScore(){
int score = 0;
for(int i=0; i<questions.length; i++){
    
    if(userAnswer[i].equals("1") && questions[i].getOpt1().equals(questions[i].getAnswer())){
        score++;
    } else if(userAnswer[i].equals("2") && questions[i].getOpt2().equals(questions[i].getAnswer())){
        score++;
    } else if(userAnswer[i].equals("3") && questions[i].getOpt3().equals(questions[i].getAnswer())){
        score++;
    } else if(userAnswer[i].equals("4") && questions[i].getOpt4().equals(questions[i].getAnswer())){
        score++;
    }
}
System.out.println("Your score is: " + score + "/" + questions.length);
}
}
