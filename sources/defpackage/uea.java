package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uea implements Runnable {
    public final byte a;
    public final qga b;
    public final TLRPC.Message c;
    public final int d;

    public uea(qga qgaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = qgaVar;
        this.c = message;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        qga qgaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                message.send_state = 2;
                qgaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                qgaVar.c0(message.id);
                int i2 = message.id;
                if (i == 0) {
                    z = false;
                }
                qgaVar.h0(i2, z);
                return;
            default:
                message.send_state = 0;
                qgaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
