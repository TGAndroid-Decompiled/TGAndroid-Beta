package defpackage;

import org.telegram.tgnet.TLRPC;
public final class o6a implements Runnable {
    public final byte a;
    public final v6a b;
    public final TLRPC.EncryptedChat c;

    public o6a(v6a v6aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = v6aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        v6a v6aVar = this.b;
        switch (b) {
            case 0:
                v6aVar.getNotificationCenter().k(38, encryptedChat);
                v6aVar.w(encryptedChat, null);
                return;
            case 1:
                v6aVar.getNotificationCenter().k(38, encryptedChat);
                v6aVar.w(encryptedChat, null);
                return;
            default:
                v6aVar.getNotificationCenter().k(38, encryptedChat);
                return;
        }
    }
}
