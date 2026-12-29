package defpackage;

import org.telegram.tgnet.TLRPC;
public final class n7a implements Runnable {
    public final byte a;
    public final t7a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public n7a(t7a t7aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = t7aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        t7a t7aVar = this.b;
        switch (b) {
            case 0:
                t7aVar.getMessagesController().k4(tL_encryptedChatDiscarded, false);
                t7aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
            default:
                t7aVar.getMessagesController().k4(tL_encryptedChatDiscarded, false);
                t7aVar.getMessagesStorage().c2(tL_encryptedChatDiscarded);
                t7aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
        }
    }
}
