package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ld7 implements Runnable {
    public final byte a;
    public final qh7 b;
    public final TLRPC.Chat c;

    public ld7(qh7 qh7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                qh7Var.getNotificationCenter().k(93, chat);
                return;
            case 1:
                qh7Var.E(chat.id, true);
                return;
            case 2:
                qh7Var.getNotificationCenter().k(93, chat);
                return;
            case 3:
                qh7Var.getNotificationCenter().k(326, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                return;
            case 4:
                qh7Var.i5(null);
                qh7Var.getNotificationCenter().k(354, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                qh7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                qh7Var.g(chat);
                return;
        }
    }
}
