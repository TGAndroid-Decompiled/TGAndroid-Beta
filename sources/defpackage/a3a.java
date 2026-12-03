package defpackage;

import org.telegram.tgnet.TLRPC;
public final class a3a implements Runnable {
    public final byte a;
    public final g3a b;
    public final TLRPC.EncryptedChat c;

    public a3a(g3a g3aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = g3aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        g3a g3aVar = this.b;
        switch (b) {
            case 0:
                g3aVar.getNotificationCenter().k(36, encryptedChat);
                g3aVar.w(encryptedChat, null);
                return;
            case 1:
                g3aVar.getNotificationCenter().k(36, encryptedChat);
                g3aVar.w(encryptedChat, null);
                return;
            default:
                g3aVar.getNotificationCenter().k(36, encryptedChat);
                return;
        }
    }
}
