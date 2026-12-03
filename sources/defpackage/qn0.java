package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class qn0 implements Runnable {
    public final byte a = 0;
    public final TLRPC.Chat b;

    public qn0(q0b q0bVar, TLRPC.Chat chat) {
        this.b = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    LaunchActivity.Q().showAsSheet(new jp0(-chat.id), obj);
                    return;
                }
                return;
            default:
                q0b.b2(p7b.e0(chat, true));
                return;
        }
    }

    public qn0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
