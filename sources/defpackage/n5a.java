package defpackage;

import org.telegram.tgnet.TLRPC;
public final class n5a implements Runnable {
    public final byte a;
    public final t5a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public n5a(t5a t5aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = t5aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        t5a t5aVar = this.b;
        switch (b) {
            case 0:
                t5aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                t5aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
            default:
                t5aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                t5aVar.getMessagesStorage().Y1(tL_encryptedChatDiscarded);
                t5aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
        }
    }
}
