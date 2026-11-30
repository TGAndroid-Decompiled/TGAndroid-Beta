package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i1a implements Runnable {
    public final byte a;
    public final o1a b;
    public final TLRPC.EncryptedChat c;

    public i1a(o1a o1aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = o1aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        o1a o1aVar = this.b;
        switch (b) {
            case 0:
                o1aVar.getNotificationCenter().k(36, encryptedChat);
                o1aVar.w(encryptedChat, null);
                return;
            case 1:
                o1aVar.getNotificationCenter().k(36, encryptedChat);
                o1aVar.w(encryptedChat, null);
                return;
            default:
                o1aVar.getNotificationCenter().k(36, encryptedChat);
                return;
        }
    }
}
