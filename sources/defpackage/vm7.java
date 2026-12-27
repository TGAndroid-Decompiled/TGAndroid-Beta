package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vm7 implements Runnable {
    public final byte a;
    public final kq7 b;
    public final TLRPC.Chat c;

    public vm7(kq7 kq7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                kq7Var.getNotificationCenter().k(93, chat);
                return;
            case 1:
                kq7Var.E(chat.id, true);
                return;
            case 2:
                kq7Var.getNotificationCenter().k(93, chat);
                return;
            case 3:
                kq7Var.getNotificationCenter().k(330, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                return;
            case 4:
                kq7Var.o5(null);
                kq7Var.getNotificationCenter().k(358, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                kq7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                kq7Var.g(chat);
                return;
        }
    }
}
