package defpackage;

import org.telegram.tgnet.TLRPC;
public final class m6a implements Runnable {
    public final byte a;
    public final t6a b;
    public final TLRPC.EncryptedChat c;

    public m6a(t6a t6aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = t6aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        t6a t6aVar = this.b;
        switch (b) {
            case 0:
                t6aVar.getNotificationCenter().k(38, encryptedChat);
                t6aVar.w(encryptedChat, null);
                return;
            case 1:
                t6aVar.getNotificationCenter().k(38, encryptedChat);
                t6aVar.w(encryptedChat, null);
                return;
            default:
                t6aVar.getNotificationCenter().k(38, encryptedChat);
                return;
        }
    }
}
