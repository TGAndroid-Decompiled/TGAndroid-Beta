package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ufa implements Runnable {
    public final byte a;
    public final bga b;
    public final TLRPC.EncryptedChat c;

    public ufa(bga bgaVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = bgaVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        bga bgaVar = this.b;
        switch (b) {
            case 0:
                bgaVar.getNotificationCenter().k(38, encryptedChat);
                bgaVar.w(encryptedChat, null);
                return;
            case 1:
                bgaVar.getNotificationCenter().k(38, encryptedChat);
                bgaVar.w(encryptedChat, null);
                return;
            default:
                bgaVar.getNotificationCenter().k(38, encryptedChat);
                return;
        }
    }
}
