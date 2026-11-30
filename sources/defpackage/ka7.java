package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ka7 implements Runnable {
    public final byte a;
    public final ce7 b;
    public final TLRPC.Chat c;

    public ka7(ce7 ce7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                ce7Var.getNotificationCenter().k(91, chat);
                return;
            case 1:
                ce7Var.E(chat.id, true);
                return;
            case 2:
                ce7Var.getNotificationCenter().k(91, chat);
                return;
            case 3:
                ce7Var.getNotificationCenter().k(324, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                return;
            case 4:
                ce7Var.h5(null);
                ce7Var.getNotificationCenter().k(352, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                ce7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                ce7Var.g(chat);
                return;
        }
    }
}
