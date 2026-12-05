package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i4a implements Runnable {
    public final byte a;
    public final p4a b;
    public final TLRPC.EncryptedChat c;

    public i4a(p4a p4aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = p4aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        p4a p4aVar = this.b;
        switch (b) {
            case 0:
                p4aVar.getNotificationCenter().k(38, encryptedChat);
                p4aVar.w(encryptedChat, null);
                return;
            case 1:
                p4aVar.getNotificationCenter().k(38, encryptedChat);
                p4aVar.w(encryptedChat, null);
                return;
            default:
                p4aVar.getNotificationCenter().k(38, encryptedChat);
                return;
        }
    }
}
