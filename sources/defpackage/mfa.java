package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mfa implements Runnable {
    public final byte a;
    public final tfa b;
    public final TLRPC.EncryptedChat c;

    public mfa(tfa tfaVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = tfaVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        tfa tfaVar = this.b;
        switch (b) {
            case 0:
                tfaVar.getNotificationCenter().k(38, encryptedChat);
                tfaVar.w(encryptedChat, null);
                return;
            case 1:
                tfaVar.getNotificationCenter().k(38, encryptedChat);
                tfaVar.w(encryptedChat, null);
                return;
            default:
                tfaVar.getNotificationCenter().k(38, encryptedChat);
                return;
        }
    }
}
