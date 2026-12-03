package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class pn0 implements Runnable {
    public final byte a = 0;
    public final TLRPC.Chat b;

    public pn0(p0b p0bVar, TLRPC.Chat chat) {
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
                    LaunchActivity.Q().showAsSheet(new ip0(-chat.id), obj);
                    return;
                }
                return;
            default:
                p0b.b2(o7b.e0(chat, true));
                return;
        }
    }

    public pn0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
