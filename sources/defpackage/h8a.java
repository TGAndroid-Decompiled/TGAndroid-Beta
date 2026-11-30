package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h8a implements Runnable {
    public final byte a;
    public final eaa b;
    public final TLRPC.Message c;
    public final int d;

    public h8a(eaa eaaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = eaaVar;
        this.c = message;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        eaa eaaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                message.send_state = 2;
                eaaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                eaaVar.c0(message.id);
                int i2 = message.id;
                if (i == 0) {
                    z = false;
                }
                eaaVar.h0(i2, z);
                return;
            default:
                message.send_state = 0;
                eaaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
