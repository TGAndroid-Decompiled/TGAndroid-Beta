package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pca implements Runnable {
    public final byte a;
    public final kea b;
    public final TLRPC.Message c;
    public final int d;

    public pca(kea keaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = keaVar;
        this.c = message;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        kea keaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                message.send_state = 2;
                keaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                keaVar.c0(message.id);
                int i2 = message.id;
                if (i == 0) {
                    z = false;
                }
                keaVar.h0(i2, z);
                return;
            default:
                message.send_state = 0;
                keaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
