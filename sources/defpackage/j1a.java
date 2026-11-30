package defpackage;

import org.telegram.tgnet.TLRPC;
public final class j1a implements Runnable {
    public final byte a;
    public final o1a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public j1a(o1a o1aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = o1aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        o1a o1aVar = this.b;
        switch (b) {
            case 0:
                o1aVar.getMessagesController().f4(tL_encryptedChatDiscarded, false);
                o1aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                return;
            default:
                o1aVar.getMessagesController().f4(tL_encryptedChatDiscarded, false);
                o1aVar.getMessagesStorage().X1(tL_encryptedChatDiscarded);
                o1aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                return;
        }
    }
}
