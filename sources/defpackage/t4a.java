package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t4a implements Runnable {
    public final byte a;
    public final z4a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public t4a(z4a z4aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = z4aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        z4a z4aVar = this.b;
        switch (b) {
            case 0:
                z4aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                z4aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
            default:
                z4aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                z4aVar.getMessagesStorage().Y1(tL_encryptedChatDiscarded);
                z4aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
        }
    }
}
