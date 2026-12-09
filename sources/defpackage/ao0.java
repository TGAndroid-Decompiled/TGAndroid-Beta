package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ao0 implements Runnable {
    public final byte a = 1;
    public final TLRPC.Chat b;

    public ao0(h3b h3bVar, TLRPC.Chat chat) {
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
                    LaunchActivity.Q().showAsSheet(new tp0(-chat.id), obj);
                    return;
                }
                return;
            default:
                h3b.b2(hab.e0(chat, true));
                return;
        }
    }

    public ao0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
