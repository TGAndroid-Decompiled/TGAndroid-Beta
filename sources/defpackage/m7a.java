package defpackage;

import org.telegram.tgnet.TLRPC;
public final class m7a implements Runnable {
    public final byte a;
    public final t7a b;
    public final TLRPC.EncryptedChat c;

    public m7a(t7a t7aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = t7aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        t7a t7aVar = this.b;
        switch (b) {
            case 0:
                t7aVar.getNotificationCenter().k(38, encryptedChat);
                t7aVar.w(encryptedChat, null);
                return;
            case 1:
                t7aVar.getNotificationCenter().k(38, encryptedChat);
                t7aVar.w(encryptedChat, null);
                return;
            default:
                t7aVar.getNotificationCenter().k(38, encryptedChat);
                return;
        }
    }
}
