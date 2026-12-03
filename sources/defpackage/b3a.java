package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b3a implements Runnable {
    public final byte a;
    public final g3a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public b3a(g3a g3aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = g3aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        g3a g3aVar = this.b;
        switch (b) {
            case 0:
                g3aVar.getMessagesController().e4(tL_encryptedChatDiscarded, false);
                g3aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                return;
            default:
                g3aVar.getMessagesController().e4(tL_encryptedChatDiscarded, false);
                g3aVar.getMessagesStorage().X1(tL_encryptedChatDiscarded);
                g3aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                return;
        }
    }
}
