package defpackage;

import org.telegram.tgnet.TLRPC;
public final class m5a implements Runnable {
    public final byte a;
    public final t5a b;
    public final TLRPC.EncryptedChat c;

    public m5a(t5a t5aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = t5aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        t5a t5aVar = this.b;
        switch (b) {
            case 0:
                t5aVar.getNotificationCenter().k(38, encryptedChat);
                t5aVar.w(encryptedChat, null);
                return;
            case 1:
                t5aVar.getNotificationCenter().k(38, encryptedChat);
                t5aVar.w(encryptedChat, null);
                return;
            default:
                t5aVar.getNotificationCenter().k(38, encryptedChat);
                return;
        }
    }
}
