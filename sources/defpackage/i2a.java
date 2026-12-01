package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i2a implements Runnable {
    public final byte a;
    public final n2a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public i2a(n2a n2aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = n2aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        n2a n2aVar = this.b;
        switch (b) {
            case 0:
                n2aVar.getMessagesController().f4(tL_encryptedChatDiscarded, false);
                n2aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                return;
            default:
                n2aVar.getMessagesController().f4(tL_encryptedChatDiscarded, false);
                n2aVar.getMessagesStorage().X1(tL_encryptedChatDiscarded);
                n2aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                return;
        }
    }
}
