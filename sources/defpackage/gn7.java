package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gn7 implements Runnable {
    public final byte a;
    public final pq7 b;
    public final TLRPC.Chat c;

    public gn7(pq7 pq7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                pq7Var.getNotificationCenter().k(93, chat);
                return;
            case 1:
                pq7Var.E(chat.id, true);
                return;
            case 2:
                pq7Var.getNotificationCenter().k(93, chat);
                return;
            case 3:
                pq7Var.getNotificationCenter().k(330, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                return;
            case 4:
                pq7Var.m5(null);
                pq7Var.getNotificationCenter().k(358, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                pq7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                pq7Var.g(chat);
                return;
        }
    }
}
