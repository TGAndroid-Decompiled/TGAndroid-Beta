package defpackage;

import org.telegram.tgnet.TLRPC;
public final class l6a implements Runnable {
    public final byte a;
    public final s6a b;
    public final TLRPC.EncryptedChat c;

    public l6a(s6a s6aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = s6aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        s6a s6aVar = this.b;
        switch (b) {
            case 0:
                s6aVar.getNotificationCenter().k(38, encryptedChat);
                s6aVar.w(encryptedChat, null);
                return;
            case 1:
                s6aVar.getNotificationCenter().k(38, encryptedChat);
                s6aVar.w(encryptedChat, null);
                return;
            default:
                s6aVar.getNotificationCenter().k(38, encryptedChat);
                return;
        }
    }
}
