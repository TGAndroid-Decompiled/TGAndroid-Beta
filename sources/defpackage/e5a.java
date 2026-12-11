package defpackage;

import org.telegram.tgnet.TLRPC;
public final class e5a implements Runnable {
    public final byte a;
    public final l5a b;
    public final TLRPC.EncryptedChat c;

    public e5a(l5a l5aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = l5aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        l5a l5aVar = this.b;
        switch (b) {
            case 0:
                l5aVar.getNotificationCenter().k(38, encryptedChat);
                l5aVar.w(encryptedChat, null);
                return;
            case 1:
                l5aVar.getNotificationCenter().k(38, encryptedChat);
                l5aVar.w(encryptedChat, null);
                return;
            default:
                l5aVar.getNotificationCenter().k(38, encryptedChat);
                return;
        }
    }
}
