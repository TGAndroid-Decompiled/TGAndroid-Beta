package defpackage;

import org.telegram.tgnet.TLRPC;
public final class m2a implements Runnable {
    public final byte a;
    public final r2a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public m2a(r2a r2aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = r2aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        r2a r2aVar = this.b;
        switch (b) {
            case 0:
                r2aVar.getMessagesController().f4(tL_encryptedChatDiscarded, false);
                r2aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                return;
            default:
                r2aVar.getMessagesController().f4(tL_encryptedChatDiscarded, false);
                r2aVar.getMessagesStorage().X1(tL_encryptedChatDiscarded);
                r2aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                return;
        }
    }
}
