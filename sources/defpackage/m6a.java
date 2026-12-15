package defpackage;

import org.telegram.tgnet.TLRPC;
public final class m6a implements Runnable {
    public final byte a;
    public final s6a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public m6a(s6a s6aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = s6aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        s6a s6aVar = this.b;
        switch (b) {
            case 0:
                s6aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                s6aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
            default:
                s6aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                s6aVar.getMessagesStorage().a2(tL_encryptedChatDiscarded);
                s6aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
        }
    }
}
