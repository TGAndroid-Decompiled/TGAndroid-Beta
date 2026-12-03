package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pc7 implements Runnable {
    public final byte a;
    public final ah7 b;
    public final TLRPC.Chat c;

    public pc7(ah7 ah7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                ah7Var.getNotificationCenter().k(91, chat);
                return;
            case 1:
                ah7Var.E(chat.id, true);
                return;
            case 2:
                ah7Var.getNotificationCenter().k(91, chat);
                return;
            case 3:
                ah7Var.getNotificationCenter().k(324, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                return;
            case 4:
                ah7Var.i5(null);
                ah7Var.getNotificationCenter().k(352, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                ah7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                ah7Var.g(chat);
                return;
        }
    }
}
