package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fe7 implements Runnable {
    public final byte a;
    public final li7 b;
    public final TLRPC.Chat c;

    public fe7(li7 li7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                li7Var.getNotificationCenter().k(93, chat);
                return;
            case 1:
                li7Var.E(chat.id, true);
                return;
            case 2:
                li7Var.getNotificationCenter().k(93, chat);
                return;
            case 3:
                li7Var.getNotificationCenter().k(326, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                return;
            case 4:
                li7Var.i5(null);
                li7Var.getNotificationCenter().k(354, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                li7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                li7Var.g(chat);
                return;
        }
    }
}
