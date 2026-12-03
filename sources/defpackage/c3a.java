package defpackage;

import org.telegram.tgnet.TLRPC;
public final class c3a implements Runnable {
    public final byte a;
    public final h3a b;
    public final TLRPC.TL_encryptedChatDiscarded c;

    public c3a(h3a h3aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = h3aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        h3a h3aVar = this.b;
        switch (b) {
            case 0:
                h3aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                h3aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                return;
            default:
                h3aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                h3aVar.getMessagesStorage().Y1(tL_encryptedChatDiscarded);
                h3aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                return;
        }
    }
}
