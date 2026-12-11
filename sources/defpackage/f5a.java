package defpackage;

import org.telegram.tgnet.TLRPC;
public final class f5a implements Runnable {
    public final byte a;
    public final l5a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public f5a(l5a l5aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = l5aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        l5a l5aVar = this.b;
        switch (b) {
            case 0:
                l5aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                l5aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
            default:
                l5aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                l5aVar.getMessagesStorage().Y1(tL_encryptedChatDiscarded);
                l5aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
        }
    }
}
