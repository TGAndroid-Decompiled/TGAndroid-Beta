package defpackage;

import org.telegram.tgnet.TLRPC;
public final class o1a implements Runnable {
    public final byte a;
    public final t1a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public o1a(t1a t1aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = t1aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        t1a t1aVar = this.b;
        switch (b) {
            case 0:
                t1aVar.getMessagesController().k4(tL_encryptedChatDiscarded, false);
                t1aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
            default:
                t1aVar.getMessagesController().k4(tL_encryptedChatDiscarded, false);
                t1aVar.getMessagesStorage().c2(tL_encryptedChatDiscarded);
                t1aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
        }
    }
}
