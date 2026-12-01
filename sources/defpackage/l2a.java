package defpackage;

import org.telegram.tgnet.TLRPC;
public final class l2a implements Runnable {
    public final byte a;
    public final r2a b;
    public final TLRPC.EncryptedChat c;

    public l2a(r2a r2aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = r2aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        r2a r2aVar = this.b;
        switch (b) {
            case 0:
                r2aVar.getNotificationCenter().k(36, encryptedChat);
                r2aVar.w(encryptedChat, null);
                return;
            case 1:
                r2aVar.getNotificationCenter().k(36, encryptedChat);
                r2aVar.w(encryptedChat, null);
                return;
            default:
                r2aVar.getNotificationCenter().k(36, encryptedChat);
                return;
        }
    }
}
