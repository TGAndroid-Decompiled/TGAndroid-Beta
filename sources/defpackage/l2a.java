package defpackage;

import org.telegram.tgnet.TLRPC;
public final class l2a implements Runnable {
    public final byte a;
    public final q2a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public l2a(q2a q2aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = q2aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        q2a q2aVar = this.b;
        switch (b) {
            case 0:
                q2aVar.getMessagesController().f4(tL_encryptedChatDiscarded, false);
                q2aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                return;
            default:
                q2aVar.getMessagesController().f4(tL_encryptedChatDiscarded, false);
                q2aVar.getMessagesStorage().X1(tL_encryptedChatDiscarded);
                q2aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                return;
        }
    }
}
