package org.example.taqvim;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Component
public class UpdateHandle extends TelegramLongPollingBot {
    @Value("${bot.token}")
    private String token;
    @Value("${bot.username}")
    private String username;

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage()){
            Message message = update.getMessage();
            if (message.hasText()) {
                String text = message.getText();
                if (text.equals("/start")||text.equals("Bosh Menu")){
                    send(text.equals("Bosh Menu")?text:"tanlang",message.getChatId(),btnMenu());
                } else if (text.equals("Taqvim")) {
                    send("viloyatni tanla",message.getChatId(),btnViloyat());
                } else if (text.equals("Duo")) {
                    send("Tanlang",message.getChatId(),btnDuo());
                } else if (
                        text.equals("TOSHKENT")||
                                text.equals("NUKUS")||
                                text.equals("BUXORO")||
                                text.equals("XIVA")||
                                text.equals("JIZZAX")||
                                text.equals("QARSHI")||
                                text.equals("NAVOIY")||
                                text.equals("MARGILON")||
                                text.equals("SAMARQAND")||
                                text.equals("NAMANGAN")||
                                text.equals("ANDIJON")||
                                text.equals("QOQON")||
                                text.equals("GULISTON")||
                                text.equals("Saharlik")||
                                text.equals("Iftorlik")
                ) {
                    send(text, text.toLowerCase()+".png",message.getChatId());
                }else {
                    send(message.getChatId(),"xato");
                }
            }
        }
    }

    private void send(Long chatId,String text){
        SendMessage sendMessage=new SendMessage();
        sendMessage.setText(text);
        sendMessage.setChatId(chatId);
        try {
            execute(sendMessage);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }
    private ReplyKeyboardMarkup btnDuo(){
        ReplyKeyboardMarkup replyKeyboardMarkup=new ReplyKeyboardMarkup();
        replyKeyboardMarkup.setSelective(true);
        replyKeyboardMarkup.setResizeKeyboard(true);

        KeyboardButton btn=new KeyboardButton();
        btn.setText("Saharlik");

        KeyboardButton btn2=new KeyboardButton();
        btn2.setText("Iftorlik");

        KeyboardButton home=new KeyboardButton();
        home.setText("Bosh Menu");

        KeyboardRow row=new KeyboardRow();
        row.add(btn);
        row.add(btn2);

        KeyboardRow row1=new KeyboardRow();
        row1.add(home);

        List<KeyboardRow>rows=new ArrayList<>();
        rows.add(row);
        rows.add(row1);
        replyKeyboardMarkup.setKeyboard(rows);
        return replyKeyboardMarkup;
    }
//afasd
    private void send(String caption,String url,Long chatId){
        InputStream is = getClass()
                .getClassLoader()
                .getResourceAsStream("images/"+url);

        SendPhoto sendMessage=new SendPhoto();
        sendMessage.setPhoto(new InputFile(is, url));

        sendMessage.setCaption(caption);
        sendMessage.setChatId(chatId);
        try {
            execute(sendMessage);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }
    private void send(String text,Long chatId,ReplyKeyboardMarkup replyKeyboardMarkup){
        SendMessage sendMessage=new SendMessage();
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        sendMessage.setText(text);
        sendMessage.setChatId(chatId);
        try {
            execute(sendMessage);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }

    public ReplyKeyboardMarkup btnMenu(){
        ReplyKeyboardMarkup replyKeyboardMarkup=new ReplyKeyboardMarkup();
        KeyboardButton btn1=new KeyboardButton();
        btn1.setText("Taqvim");
        KeyboardButton btn2=new KeyboardButton();
        btn2.setText("Duo");
        KeyboardRow row=new KeyboardRow();
        row.add(btn1);
        row.add(btn2);
        List<KeyboardRow>rows=new ArrayList<>();
        rows.add(row);
        replyKeyboardMarkup.setKeyboard(rows);
        replyKeyboardMarkup.setSelective(true);
        replyKeyboardMarkup.setResizeKeyboard(true);
        return replyKeyboardMarkup;
    }
    public ReplyKeyboardMarkup btnViloyat(){
        ReplyKeyboardMarkup replyKeyboardMarkup=new ReplyKeyboardMarkup();
        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setSelective(true);

        KeyboardButton btn1=new KeyboardButton();
        btn1.setText("TOSHKENT");
        KeyboardButton btn2=new KeyboardButton();
        btn2.setText("GULISTON");
        KeyboardButton btn3=new KeyboardButton();
        btn3.setText("QOQON");
        KeyboardButton btn4=new KeyboardButton();
        btn4.setText("ANDIJON");
        KeyboardButton btn5=new KeyboardButton();
        btn5.setText("NAMANGAN");
        KeyboardButton btn6=new KeyboardButton();
        btn6.setText("SAMARQAND");
        KeyboardButton btn7=new KeyboardButton();
        btn7.setText("MARGILON");
        KeyboardButton btn8=new KeyboardButton();
        btn8.setText("NAVOIY");
        KeyboardButton btn9=new KeyboardButton();
        btn9.setText("QARSHI");
        KeyboardButton btn10=new KeyboardButton();
        btn10.setText("JIZZAX");
        KeyboardButton btn11=new KeyboardButton();
        btn11.setText("XIVA");
        KeyboardButton btn12=new KeyboardButton();
        btn12.setText("BUXORO");


        KeyboardButton btn13=new KeyboardButton();
        btn13.setText("Bosh Menu");

        KeyboardRow row1=new KeyboardRow();
        row1.add(btn1);
        row1.add(btn2);

        KeyboardRow row2=new KeyboardRow();
        row2.add(btn3);
        row2.add(btn4);

        KeyboardRow row3=new KeyboardRow();
        row3.add(btn5);
        row3.add(btn6);

        KeyboardRow row4=new KeyboardRow();
        row4.add(btn7);
        row4.add(btn8);

        KeyboardRow row5=new KeyboardRow();
        row5.add(btn9);
        row5.add(btn10);

        KeyboardRow row6=new KeyboardRow();
        row6.add(btn11);
        row6.add(btn12);

        KeyboardRow row7=new KeyboardRow();
        row7.add(btn13);

        List<KeyboardRow>rows=new ArrayList<>();
        rows.add(row1);
        rows.add(row2);
        rows.add(row3);
        rows.add(row4);
        rows.add(row5);
        rows.add(row6);
        rows.add(row7);

        replyKeyboardMarkup.setKeyboard(rows);
        return replyKeyboardMarkup;
    }

    @Override
    public String getBotToken() {
        return token;
    }

    @Override
    public String getBotUsername() {
        return username;
    }
}
