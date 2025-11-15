import java.util.*;

class Casino{
    static String p1,p2;
    static float pbal1=1000;
    static float pbal2=1000;
    Random rand=new Random();
     Scanner sc=new Scanner(System.in);
    void intro()throws InterruptedException{
        System.out.println(" ");
        Thread.sleep(1000);
        System.out.println("Welcome to The Lannisters Casino!");
        System.out.println(" ");
        Thread.sleep(1000);
        System.out.println("!!!Disclaimer: This game is only for educational and entertainment purpose..this is not a real gambling game no real money involved!!!!");
        Thread.sleep(3000);
        System.out.println("Good luck champ!!");
        
        Thread.sleep(2000);
        System.out.println(" ");
        System.out.println(" ");
        System.out.print("Player 1: Enter your name:");
        p1=sc.nextLine();
        System.out.print("Player 2: Enter your name:");
        p2=sc.nextLine();
        System.out.println(" ");
        System.out.println("Player name --- balance\n"+p1+" --- "+pbal1+"\n"+p2+" --- "+pbal2);
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("---Games and Rules---");
        System.out.println(" ");
        Thread.sleep(2000);
        System.out.println("There are 3 games:\n1. guess and win:-\n Both the player must guess a number from 1 to 10 . The player who's guess is clossest to the target number wins.");
        Thread.sleep(2000);
        System.out.println("2. high card draw:-\n Both players must draw a card from the given 13 cards .The player who drwan the card of highest value wins.  ");
        Thread.sleep(2000);
        System.out.println("3. dice duel:-\n Both player roll two dice .the player with hight sum wins.");
        System.out.println(" ");
        System.out.println(" ");
        Thread.sleep(1000);

        System.out.println("The game begins in.. ");
        
        Thread.sleep(1000);
        System.out.print("...3");
        Thread.sleep(1000);
        System.out.print("...2");
        Thread.sleep(1000);
        System.out.print("...1");
        System.out.println(" ");

    }
    
    void guessandwin()throws InterruptedException{
        Thread.sleep(1000);
        System.out.println("Game 1: guess and win:-");
        System.out.println(" ");
        Thread.sleep(1000);
        float bamount;
        while (true){
            System.out.print("Enter the betting amount: ");
            bamount=sc.nextFloat();
            
            if(pbal1>=bamount && pbal2>=bamount){
                break;
            }
            else{
                System.out.println("oops! bet amount must not exceed both the players balance amount.");
            }
        }
        pbal1-=bamount;
        pbal2-=bamount;
        
        
        int ranum=rand.nextInt(10)+1;
        System.out.println(" ");
        System.out.print(p1+" enter your guess:");
        int p1guess=sc.nextInt();
        System.out.println(" ");
        System.out.print(p2+" enter your guess:");
        int p2guess=sc.nextInt();
        System.out.println(" ");
        Thread.sleep(1000);
        System.out.println("The numbe to be guessed is "+ranum);
        Thread.sleep(1000);
        System.out.println("result in -->");
        Thread.sleep(1000);
        System.out.print("...3");
        Thread.sleep(1000);
        System.out.print("...2");
        Thread.sleep(1000);
        System.out.print("...1");


        
        if(Math.abs(ranum-p1guess)<Math.abs(ranum-p2guess)){
            System.out.println(" ");
            System.out.println(" ");
            System.out.println("!!!....The winner is "+p1+"....!!!");
            System.out.println(" ");
            Thread.sleep(1000);
            pbal1+=bamount*2;
            System.out.println("Player name --- balance\n"+p1+" --- "+pbal1+"\n"+p2+" --- "+pbal2);
        }
        else if(Math.abs(ranum-p1guess)>Math.abs(ranum-p2guess)){
            System.out.println(" ");
            System.out.println("!!!....The winner is "+p2+"....!!!");
            System.out.println(" ");
            pbal2+=bamount*2;
            System.out.println("Player name --- balance\n"+p1+" --- "+pbal1+"\n"+p2+" --- "+pbal2);
        }
        else{
            System.out.println(" ");
            System.out.println("The match is a draw!!");
            System.out.println(" ");
            System.out.println("Player name --- balance\n"+p1+" --- "+pbal1+"\n"+p2+" --- "+pbal2);
            
        }
        Thread.sleep(1000);
        if(pbal1==0){
            System.out.println(" ");
                System.out.println("The games ended because one of the players have no money left!!");
                System.out.println(" ");
                System.out.println("Player name --- balance\n"+p1+" --- "+pbal1+"\n"+p2+" --- "+pbal2);
                System.out.println(" ");
                System.out.println("The winning champion is "+p2);
                System.exit(0);}
        else if(pbal2==0){
            System.out.println(" ");
            System.out.println("The games ended because one of the players have no money left!!");
            System.out.println(" ");
                System.out.println("Player name --- balance\n"+p1+" --- "+pbal1+"\n"+p2+" --- "+pbal2);
                System.out.println(" ");
                System.out.println("The winning champion is "+p1);
                System.exit(0);
            }
        else if(pbal1==0 && pbal2==0 ){
            System.out.println(" ");
                System.out.println("...The whole game is a draw...\n Since both have insufficient balance..");
                System.out.println(" ");
                System.out.println("Player name --- balance\n"+p1+" --- "+pbal1+"\n"+p2+" --- "+pbal2);
                System.out.println(" ");
                System.exit(0);}
        else{
            System.out.println(" ");
            System.out.println(" ");
            System.out.println("Press enter to play next game: ");
            sc.nextLine();
            sc.nextLine();
            System.out.println ("The next game begins..");
            Thread.sleep(1000);
        System.out.print("...3");
        Thread.sleep(1000);
        System.out.print("...2");
        Thread.sleep(1000);
        System.out.print("...1");
        }
        
        
    }
    void highcarddraw()throws InterruptedException{
        Thread.sleep(1000);
        System.out.println(" ");
        System.out.println("Game 2: High card draw:-");
        Thread.sleep(1000);
        System.out.println(" ");
        float bamount;
        while (true){
            System.out.print("Enter the betting amount: ");
            bamount=sc.nextFloat();
            
            if(pbal1>=bamount && pbal2>=bamount){
                break;
            }

            else{
                System.out.println("oops! bet amount must not exceed both the players balance amount.");
            }
        }
        
        pbal1-=bamount;
        pbal2-=bamount;
        
       
        HashMap<Integer,String> cards=new HashMap<>();
        
        cards.put(13,"Ace card");
        cards.put(1,"number 2 card");
        cards.put(2,"number 3 card");
        cards.put(3,"number 4 card");
        cards.put(4,"number 5 card");
        cards.put(5,"number 6 card");
        cards.put(6,"number 7 card");
        cards.put(7,"number 8 card");
        cards.put(8,"number 9 card");
        cards.put(9,"number 10 card");
        cards.put(12,"king card");
        cards.put(11,"Queen card");
        cards.put(10,"jack card");
        System.out.println(" ");
        System.out.print(p1+" press enter to draw a card:");
        sc.nextLine();
        sc.nextLine();
        int p1draw=rand.nextInt(13)+1;
        
        Thread.sleep(1000);
        System.out.print(". ");
        Thread.sleep(1000);
        System.out.print(". ");
        Thread.sleep(1000);
        System.out.print(". ");
        System.out.println(" ");
        System.out.println(p1+" drawn a "+cards.get(p1draw));
        System.out.println(" ");
        System.out.print(p2+" press enter to draw a card:");
        sc.nextLine();
        System.out.println(" ");
        int p2draw=rand.nextInt(13)+1;
        
        System.out.print(". ");
        Thread.sleep(1000);
        System.out.print(". ");
        Thread.sleep(1000);
        System.out.print(". ");
        System.out.println(" ");
        System.out.println(p2+" drawn a "+cards.get(p2draw));
        System.out.println("result in -->");
        Thread.sleep(1000);
        System.out.println("3");
        Thread.sleep(1000);
        System.out.println("2");
        Thread.sleep(1000);
        System.out.println("1");
        
        Thread.sleep(1000);
        
        if(p1draw>p2draw){
            System.out.println(" ");
            System.out.println("!!!....The winner is "+p1+"....!!!");
            System.out.println(" ");
            pbal1+=bamount*2;
            System.out.println("Player name --- balance\n"+p1+" --- "+pbal1+"\n"+p2+" --- "+pbal2);
        }
        else if(p1draw<p2draw){
            System.out.println(" ");
            System.out.println("!!!....The winner is "+p2+"....!!!");
            System.out.println(" ");
            pbal2+=bamount*2;
            System.out.println("Player name --- balance\n"+p1+" --- "+pbal1+"\n"+p2+" --- "+pbal2);
        }
        else{
            System.out.println(" ");
            System.out.println("  The match is a draw!!");
            System.out.println(" ");
            System.out.println("Player name --- balance\n"+p1+" --- "+pbal1+"\n"+p2+" --- "+pbal2);
            
        }
        Thread.sleep(1000);
        if(pbal1==0){
            System.out.println(" ");
                System.out.println("The games ended because one of the players have no money left!!");
                System.out.println(" ");
                System.out.println("Player name --- balance\n"+p1+" --- "+pbal1+"\n"+p2+" --- "+pbal2);
                System.out.println(" ");
                System.out.println("The winning champion is "+p2);
                System.exit(0);}
        else if(pbal2==0){
            System.out.println(" ");
                System.out.println("The games ended because one of the players have no money left!!");
                System.out.println(" ");
                System.out.println("Player name --- balance\n"+p1+" --- "+pbal1+"\n"+p2+" --- "+pbal2);
                System.out.println(" ");
                System.out.println("The winning champion is "+p1);
                System.exit(0);
            }
        else if(pbal1==0 && pbal2==0 ){
            System.out.println(" ");
                System.out.println("...The whole game is a draw...\n Since both have insufficient balance..");
                System.out.println(" ");
                System.out.println("Player name --- balance\n"+p1+" --- "+pbal1+"\n"+p2+" --- "+pbal2);
                System.exit(0);}
        else{
            System.out.println(" ");
            System.out.println(" ");
            System.out.println("Press enter to play next game: ");
            sc.nextLine();
            
            System.out.println ("The next game begins in..");
            
        Thread.sleep(1000);
        System.out.println("3");
        Thread.sleep(1000);
        System.out.println("2");
        Thread.sleep(1000);
        System.out.println("1");
            
        }
        
    }
    
    void diceduel()throws InterruptedException{
        Thread.sleep(1000);
        System.out.println(" ");
        System.out.println("Game 3: dice duel :-");
        Thread.sleep(1000);
        float bamount;
        while(true){
            System.out.print("Enter the betting amount: ");
            bamount=sc.nextFloat();
            
            if(pbal1>=bamount && pbal2>=bamount){
                break;
            }

            else{
                System.out.println("oops! bet amount must not exceed both the players balance amount.");
            }
        }
        
        pbal1-=bamount;
        pbal2-=bamount;
        System.out.println(" ");
        System.out.println(p1+" press enter to roll two dice:");
        sc.nextLine();
        sc.nextLine();
        
        Thread.sleep(1000);
        System.out.print(". ");
        Thread.sleep(1000);
        System.out.print(". ");
        Thread.sleep(1000);
        System.out.print(". ");
        int p1r1=rand.nextInt(6)+1;
        int p1r2=rand.nextInt(6)+1;
        System.out.println(" ");
        System.out.println(p1+" rolled "+p1r1+" and "+p1r2);
        System.out.println(" ");
        System.out.println(p2+" press enter to roll two dice:");
        sc.nextLine();
        int p2r1=rand.nextInt(6)+1;
        int p2r2=rand.nextInt(6)+1;
        Thread.sleep(1000);
        System.out.print(". ");
        Thread.sleep(1000);
        System.out.print(". ");
        Thread.sleep(1000);
        System.out.print(". ");
        System.out.println(" ");
        System.out.println(p2+" rolled "+p2r1+" and "+p2r2);
        System.out.println("result in -->");
        Thread.sleep(1000);
        System.out.println("3");
        Thread.sleep(1000);
        System.out.println("2");
        Thread.sleep(1000);
        System.out.println("1");
        Thread.sleep(1000);
        
        Thread.sleep(1000);
        if(p1r1+p1r2>p2r1+p2r2){
            System.out.println(" ");
            System.out.println("!!!....The winner is "+p1+"....!!!");
            System.out.println(" ");
            pbal1+=bamount*2;
            System.out.println("Player name --- balance\n"+p1+" --- "+pbal1+"\n"+p2+" --- "+pbal2);
        }
        else if(p1r1+p1r2<p2r1+p2r2){
            System.out.println(" ");
            System.out.println("!!!....The winner is "+p2+"....!!!");
            pbal2+=bamount*2;
            System.out.println(" ");
            System.out.println("Player name --- balance\n"+p1+" --- "+pbal1+"\n"+p2+" --- "+pbal2);
        }
        else{
            System.out.println(" ");
            System.out.println("  The match is a draw!!");
            System.out.println(" ");
            System.out.println("Player name --- balance\n"+p1+" --- "+pbal1+"\n"+p2+" --- "+pbal2);
            
        }
        
        
        Thread.sleep(2000);
        
    }
    
    void end()throws InterruptedException{
        System.out.println(" ");
        System.out.println(" ");
        System.out.println(" ");
        System.out.println(" ..All 3 games ended ..\n Result:-");
        System.out.println(" ");
        System.out.print(" ");
        Thread.sleep(1000);
        System.out.println("Player name --- balance\n"+p1+" --- "+pbal1+"\n"+p2+" --- "+pbal2);
        Thread.sleep(1000);
        System.out.println(" ");
        if(pbal1>pbal2){
            System.out.println(" ");
            System.out.println("The overall champion is "+p1+"!!");
            
        }
        else if(pbal1<pbal2){
            System.out.println(" ");
            System.out.println("The overall champion is "+p2+"!!");
        }
        else{
            System.out.println(" ");
            System.out.println("  The game is a draw!!");
    }
}
public static void main(String[]args)throws InterruptedException{
    Casino c=new Casino();
        c.intro();
        c.guessandwin();
        c.highcarddraw();
        c.diceduel();
        c.end();
    }

}