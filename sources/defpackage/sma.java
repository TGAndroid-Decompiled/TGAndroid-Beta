package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sma implements Runnable {
    public final byte a;
    public final noa b;
    public final TLRPC.Message c;
    public final int d;

    public sma(noa noaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = noaVar;
        this.c = message;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        noa noaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                message.send_state = 2;
                noaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                noaVar.c0(message.id);
                int i2 = message.id;
                if (i == 0) {
                    z = false;
                }
                noaVar.h0(i2, z);
                return;
            default:
                message.send_state = 0;
                noaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
