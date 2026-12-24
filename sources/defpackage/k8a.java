package defpackage;

import org.telegram.tgnet.TLRPC;
public final class k8a implements Runnable {
    public final byte a;
    public final q8a b;
    public final TLRPC.EncryptedChat c;

    public k8a(q8a q8aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = q8aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        q8a q8aVar = this.b;
        switch (b) {
            case 0:
                q8aVar.getNotificationCenter().k(38, encryptedChat);
                q8aVar.w(encryptedChat, null);
                return;
            case 1:
                q8aVar.getNotificationCenter().k(38, encryptedChat);
                q8aVar.w(encryptedChat, null);
                return;
            default:
                q8aVar.getNotificationCenter().k(38, encryptedChat);
                return;
        }
    }
}
