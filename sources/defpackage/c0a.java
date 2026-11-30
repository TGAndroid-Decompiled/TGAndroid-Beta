package defpackage;

import org.telegram.tgnet.TLRPC;
public final class c0a implements Runnable {
    public final byte a;
    public final h0a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public c0a(h0a h0aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = h0aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        h0a h0aVar = this.b;
        switch (b) {
            case 0:
                h0aVar.getMessagesController().f4(tL_encryptedChatDiscarded, false);
                h0aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                return;
            default:
                h0aVar.getMessagesController().f4(tL_encryptedChatDiscarded, false);
                h0aVar.getMessagesStorage().X1(tL_encryptedChatDiscarded);
                h0aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                return;
        }
    }
}
