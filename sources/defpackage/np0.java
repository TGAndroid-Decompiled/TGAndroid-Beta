package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class np0 implements Runnable {
    public final byte a = 1;
    public final TLRPC.Chat b;

    public np0(geb gebVar, TLRPC.Chat chat) {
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
                    LaunchActivity.R().showAsSheet(new fr0(-chat.id), obj);
                    return;
                }
                return;
            default:
                geb.h2(elb.m0(chat, true));
                return;
        }
    }

    public np0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
