package defpackage;

import org.telegram.tgnet.TLRPC;
public final class s4a implements Runnable {
    public final byte a;
    public final z4a b;
    public final TLRPC.EncryptedChat c;

    public s4a(z4a z4aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = z4aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        z4a z4aVar = this.b;
        switch (b) {
            case 0:
                z4aVar.getNotificationCenter().k(38, encryptedChat);
                z4aVar.w(encryptedChat, null);
                return;
            case 1:
                z4aVar.getNotificationCenter().k(38, encryptedChat);
                z4aVar.w(encryptedChat, null);
                return;
            default:
                z4aVar.getNotificationCenter().k(38, encryptedChat);
                return;
        }
    }
}
