package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fea implements Runnable {
    public final byte a;
    public final lea b;
    public final TLRPC.EncryptedChat c;

    public fea(lea leaVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = leaVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        lea leaVar = this.b;
        switch (b) {
            case 0:
                leaVar.getNotificationCenter().k(38, encryptedChat);
                leaVar.w(encryptedChat, null);
                return;
            case 1:
                leaVar.getNotificationCenter().k(38, encryptedChat);
                leaVar.w(encryptedChat, null);
                return;
            default:
                leaVar.getNotificationCenter().k(38, encryptedChat);
                return;
        }
    }
}
