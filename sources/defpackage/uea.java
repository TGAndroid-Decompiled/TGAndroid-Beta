package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uea implements Runnable {
    public final byte a;
    public final bfa b;
    public final TLRPC.EncryptedChat c;

    public uea(bfa bfaVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = bfaVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        bfa bfaVar = this.b;
        switch (b) {
            case 0:
                bfaVar.getNotificationCenter().k(38, encryptedChat);
                bfaVar.w(encryptedChat, null);
                return;
            case 1:
                bfaVar.getNotificationCenter().k(38, encryptedChat);
                bfaVar.w(encryptedChat, null);
                return;
            default:
                bfaVar.getNotificationCenter().k(38, encryptedChat);
                return;
        }
    }
}
