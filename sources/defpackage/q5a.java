package defpackage;

import org.telegram.tgnet.TLRPC;
public final class q5a implements Runnable {
    public final byte a;
    public final y5a b;
    public final TLRPC.EncryptedChat c;

    public q5a(y5a y5aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = y5aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        y5a y5aVar = this.b;
        switch (b) {
            case 0:
                y5aVar.getNotificationCenter().k(38, encryptedChat);
                y5aVar.w(encryptedChat, null);
                return;
            case 1:
                y5aVar.getNotificationCenter().k(38, encryptedChat);
                y5aVar.w(encryptedChat, null);
                return;
            default:
                y5aVar.getNotificationCenter().k(38, encryptedChat);
                return;
        }
    }
}
