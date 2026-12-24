package defpackage;

import org.telegram.tgnet.TLRPC;
public final class eoa implements Runnable {
    public final byte a;
    public final eqa b;
    public final TLRPC.Message c;
    public final int d;

    public eoa(eqa eqaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = message;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        eqa eqaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                message.send_state = 2;
                eqaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                eqaVar.c0(message.id);
                int i2 = message.id;
                if (i == 0) {
                    z = false;
                }
                eqaVar.h0(i2, z);
                return;
            default:
                message.send_state = 0;
                eqaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
