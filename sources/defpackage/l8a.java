package defpackage;

import org.telegram.tgnet.TLRPC;
public final class l8a implements Runnable {
    public final byte a;
    public final q8a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public l8a(q8a q8aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = q8aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        q8a q8aVar = this.b;
        switch (b) {
            case 0:
                q8aVar.getMessagesController().i4(tL_encryptedChatDiscarded, false);
                q8aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
            default:
                q8aVar.getMessagesController().i4(tL_encryptedChatDiscarded, false);
                q8aVar.getMessagesStorage().a2(tL_encryptedChatDiscarded);
                q8aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
        }
    }
}
