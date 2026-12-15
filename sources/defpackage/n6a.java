package defpackage;

import org.telegram.tgnet.TLRPC;
public final class n6a implements Runnable {
    public final byte a;
    public final t6a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public n6a(t6a t6aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = t6aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        t6a t6aVar = this.b;
        switch (b) {
            case 0:
                t6aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                t6aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
            default:
                t6aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                t6aVar.getMessagesStorage().a2(tL_encryptedChatDiscarded);
                t6aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
        }
    }
}
