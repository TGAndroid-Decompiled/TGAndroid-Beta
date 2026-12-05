package defpackage;

import org.telegram.tgnet.TLRPC;
public final class j4a implements Runnable {
    public final byte a;
    public final p4a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public j4a(p4a p4aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = p4aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        p4a p4aVar = this.b;
        switch (b) {
            case 0:
                p4aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                p4aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
            default:
                p4aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                p4aVar.getMessagesStorage().Y1(tL_encryptedChatDiscarded);
                p4aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
        }
    }
}
