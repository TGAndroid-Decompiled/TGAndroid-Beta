package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gea implements Runnable {
    public final byte a;
    public final lea b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public gea(lea leaVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = leaVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        lea leaVar = this.b;
        switch (b) {
            case 0:
                leaVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                leaVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
            default:
                leaVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                leaVar.getMessagesStorage().a2(tL_encryptedChatDiscarded);
                leaVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
        }
    }
}
