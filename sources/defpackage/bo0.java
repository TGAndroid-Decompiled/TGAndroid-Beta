package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class bo0 implements Runnable {
    public final byte a = 0;
    public final TLRPC.Chat b;

    public bo0(v4b v4bVar, TLRPC.Chat chat) {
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
                    LaunchActivity.Q().showAsSheet(new up0(-chat.id), obj);
                    return;
                }
                return;
            default:
                v4b.d2(vbb.f0(chat, true));
                return;
        }
    }

    public bo0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
