package defpackage;

import org.telegram.tgnet.TLRPC;
public final class n1a implements Runnable {
    public final byte a;
    public final t1a b;
    public final TLRPC.EncryptedChat c;

    public n1a(t1a t1aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = t1aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        t1a t1aVar = this.b;
        switch (b) {
            case 0:
                t1aVar.getNotificationCenter().k(38, encryptedChat);
                t1aVar.w(encryptedChat, null);
                return;
            case 1:
                t1aVar.getNotificationCenter().k(38, encryptedChat);
                t1aVar.w(encryptedChat, null);
                return;
            default:
                t1aVar.getNotificationCenter().k(38, encryptedChat);
                return;
        }
    }
}
