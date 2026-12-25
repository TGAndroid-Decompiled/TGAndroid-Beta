package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ena implements Runnable {
    public final byte a;
    public final epa b;
    public final TLRPC.Message c;
    public final int d;

    public ena(epa epaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = epaVar;
        this.c = message;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        epa epaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                message.send_state = 2;
                epaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                epaVar.c0(message.id);
                int i2 = message.id;
                if (i == 0) {
                    z = false;
                }
                epaVar.h0(i2, z);
                return;
            default:
                message.send_state = 0;
                epaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
