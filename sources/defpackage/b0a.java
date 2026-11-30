package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b0a implements Runnable {
    public final byte a;
    public final h0a b;
    public final TLRPC.EncryptedChat c;

    public b0a(h0a h0aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = h0aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        h0a h0aVar = this.b;
        switch (b) {
            case 0:
                h0aVar.getNotificationCenter().k(36, encryptedChat);
                h0aVar.w(encryptedChat, null);
                return;
            case 1:
                h0aVar.getNotificationCenter().k(36, encryptedChat);
                h0aVar.w(encryptedChat, null);
                return;
            default:
                h0aVar.getNotificationCenter().k(36, encryptedChat);
                return;
        }
    }
}
