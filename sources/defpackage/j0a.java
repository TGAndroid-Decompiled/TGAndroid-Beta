package defpackage;

import org.telegram.tgnet.TLRPC;
public final class j0a implements Runnable {
    public final byte a;
    public final p0a b;
    public final TLRPC.EncryptedChat c;

    public j0a(p0a p0aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = p0aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        p0a p0aVar = this.b;
        switch (b) {
            case 0:
                p0aVar.getNotificationCenter().k(36, encryptedChat);
                p0aVar.w(encryptedChat, null);
                return;
            case 1:
                p0aVar.getNotificationCenter().k(36, encryptedChat);
                p0aVar.w(encryptedChat, null);
                return;
            default:
                p0aVar.getNotificationCenter().k(36, encryptedChat);
                return;
        }
    }
}
