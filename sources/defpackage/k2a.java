package defpackage;

import org.telegram.tgnet.TLRPC;
public final class k2a implements Runnable {
    public final byte a;
    public final q2a b;
    public final TLRPC.EncryptedChat c;

    public k2a(q2a q2aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = q2aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        q2a q2aVar = this.b;
        switch (b) {
            case 0:
                q2aVar.getNotificationCenter().k(36, encryptedChat);
                q2aVar.w(encryptedChat, null);
                return;
            case 1:
                q2aVar.getNotificationCenter().k(36, encryptedChat);
                q2aVar.w(encryptedChat, null);
                return;
            default:
                q2aVar.getNotificationCenter().k(36, encryptedChat);
                return;
        }
    }
}
