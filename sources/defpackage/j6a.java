package defpackage;

import org.telegram.tgnet.TLRPC;
public final class j6a implements Runnable {
    public final byte a;
    public final p6a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public j6a(p6a p6aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = p6aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        p6a p6aVar = this.b;
        switch (b) {
            case 0:
                p6aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                p6aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
            default:
                p6aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                p6aVar.getMessagesStorage().Z1(tL_encryptedChatDiscarded);
                p6aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
        }
    }
}
