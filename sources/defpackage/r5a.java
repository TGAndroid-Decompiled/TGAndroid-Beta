package defpackage;

import org.telegram.tgnet.TLRPC;
public final class r5a implements Runnable {
    public final byte a;
    public final y5a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public r5a(y5a y5aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = y5aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        y5a y5aVar = this.b;
        switch (b) {
            case 0:
                y5aVar.getMessagesController().m4(tL_encryptedChatDiscarded, false);
                y5aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
            default:
                y5aVar.getMessagesController().m4(tL_encryptedChatDiscarded, false);
                y5aVar.getMessagesStorage().b2(tL_encryptedChatDiscarded);
                y5aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
        }
    }
}
