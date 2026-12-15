package defpackage;

import org.telegram.tgnet.TLRPC;
public final class p6a implements Runnable {
    public final byte a;
    public final v6a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public p6a(v6a v6aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = v6aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        v6a v6aVar = this.b;
        switch (b) {
            case 0:
                v6aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                v6aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
            default:
                v6aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                v6aVar.getMessagesStorage().a2(tL_encryptedChatDiscarded);
                v6aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
        }
    }
}
