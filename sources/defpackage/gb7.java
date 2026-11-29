package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gb7 implements Runnable {
    public final byte a;
    public final ye7 b;
    public final TLRPC.Chat c;

    public gb7(ye7 ye7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                ye7Var.getNotificationCenter().k(91, chat);
                return;
            case 1:
                ye7Var.E(chat.id, true);
                return;
            case 2:
                ye7Var.getNotificationCenter().k(91, chat);
                return;
            case 3:
                ye7Var.getNotificationCenter().k(324, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                return;
            case 4:
                ye7Var.i5(null);
                ye7Var.getNotificationCenter().k(352, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                ye7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                ye7Var.g(chat);
                return;
        }
    }
}
