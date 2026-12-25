package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vea implements Runnable {
    public final byte a;
    public final bfa b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public vea(bfa bfaVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = bfaVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        bfa bfaVar = this.b;
        switch (b) {
            case 0:
                bfaVar.getMessagesController().l4(tL_encryptedChatDiscarded, false);
                bfaVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
            default:
                bfaVar.getMessagesController().l4(tL_encryptedChatDiscarded, false);
                bfaVar.getMessagesStorage().a2(tL_encryptedChatDiscarded);
                bfaVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
        }
    }
}
