package defpackage;

import org.telegram.tgnet.TLRPC;
public final class re7 implements Runnable {
    public final byte a;
    public final xi7 b;
    public final TLRPC.Chat c;

    public re7(xi7 xi7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                xi7Var.getNotificationCenter().k(93, chat);
                return;
            case 1:
                xi7Var.E(chat.id, true);
                return;
            case 2:
                xi7Var.getNotificationCenter().k(93, chat);
                return;
            case 3:
                xi7Var.getNotificationCenter().k(326, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                return;
            case 4:
                xi7Var.i5(null);
                xi7Var.getNotificationCenter().k(354, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                xi7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                xi7Var.g(chat);
                return;
        }
    }
}
