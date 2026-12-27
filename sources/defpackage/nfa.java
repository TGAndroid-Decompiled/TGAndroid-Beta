package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nfa implements Runnable {
    public final byte a;
    public final tfa b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public nfa(tfa tfaVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = tfaVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        tfa tfaVar = this.b;
        switch (b) {
            case 0:
                tfaVar.getMessagesController().m4(tL_encryptedChatDiscarded, false);
                tfaVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
            default:
                tfaVar.getMessagesController().m4(tL_encryptedChatDiscarded, false);
                tfaVar.getMessagesStorage().b2(tL_encryptedChatDiscarded);
                tfaVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                return;
        }
    }
}
