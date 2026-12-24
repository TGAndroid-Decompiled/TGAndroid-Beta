package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vfa implements Runnable {
    public final byte a;
    public final bga b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public vfa(bga bgaVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = bgaVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        bga bgaVar = this.b;
        switch (b) {
            case 0:
                bgaVar.getMessagesController().k4(tL_encryptedChatDiscarded, false);
                bgaVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
            default:
                bgaVar.getMessagesController().k4(tL_encryptedChatDiscarded, false);
                bgaVar.getMessagesStorage().a2(tL_encryptedChatDiscarded);
                bgaVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
        }
    }
}
