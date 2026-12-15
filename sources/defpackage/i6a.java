package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i6a implements Runnable {
    public final byte a;
    public final p6a b;
    public final TLRPC.EncryptedChat c;

    public i6a(p6a p6aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = p6aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        p6a p6aVar = this.b;
        switch (b) {
            case 0:
                p6aVar.getNotificationCenter().k(38, encryptedChat);
                p6aVar.w(encryptedChat, null);
                return;
            case 1:
                p6aVar.getNotificationCenter().k(38, encryptedChat);
                p6aVar.w(encryptedChat, null);
                return;
            default:
                p6aVar.getNotificationCenter().k(38, encryptedChat);
                return;
        }
    }
}
