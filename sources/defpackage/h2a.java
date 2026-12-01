package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h2a implements Runnable {
    public final byte a;
    public final n2a b;
    public final TLRPC.EncryptedChat c;

    public h2a(n2a n2aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = n2aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        n2a n2aVar = this.b;
        switch (b) {
            case 0:
                n2aVar.getNotificationCenter().k(36, encryptedChat);
                n2aVar.w(encryptedChat, null);
                return;
            case 1:
                n2aVar.getNotificationCenter().k(36, encryptedChat);
                n2aVar.w(encryptedChat, null);
                return;
            default:
                n2aVar.getNotificationCenter().k(36, encryptedChat);
                return;
        }
    }
}
