package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class qp0 implements Runnable {
    public final byte a = 1;
    public final TLRPC.Chat b;

    public qp0(ndb ndbVar, TLRPC.Chat chat) {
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
                    LaunchActivity.R().showAsSheet(new jr0(-chat.id), obj);
                    return;
                }
                return;
            default:
                ndb.h2(mkb.l0(chat, true));
                return;
        }
    }

    public qp0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
