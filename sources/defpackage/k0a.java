package defpackage;

import org.telegram.tgnet.TLRPC;
public final class k0a implements Runnable {
    public final byte a;
    public final p0a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public k0a(p0a p0aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = p0aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        p0a p0aVar = this.b;
        switch (b) {
            case 0:
                p0aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                p0aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                return;
            default:
                p0aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                p0aVar.getMessagesStorage().X1(tL_encryptedChatDiscarded);
                p0aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                return;
        }
    }
}
