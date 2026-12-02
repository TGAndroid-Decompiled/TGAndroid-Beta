package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b3a implements Runnable {
    public final byte a;
    public final h3a b;
    public final TLRPC.EncryptedChat c;

    public b3a(h3a h3aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = h3aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        h3a h3aVar = this.b;
        switch (b) {
            case 0:
                h3aVar.getNotificationCenter().k(36, encryptedChat);
                h3aVar.w(encryptedChat, null);
                return;
            case 1:
                h3aVar.getNotificationCenter().k(36, encryptedChat);
                h3aVar.w(encryptedChat, null);
                return;
            default:
                h3aVar.getNotificationCenter().k(36, encryptedChat);
                return;
        }
    }
}
