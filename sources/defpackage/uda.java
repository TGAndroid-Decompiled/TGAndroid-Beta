package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uda implements Runnable {
    public final byte a;
    public final qfa b;
    public final TLRPC.Message c;
    public final int d;

    public uda(qfa qfaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = qfaVar;
        this.c = message;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        qfa qfaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                message.send_state = 2;
                qfaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                qfaVar.c0(message.id);
                int i2 = message.id;
                if (i == 0) {
                    z = false;
                }
                qfaVar.h0(i2, z);
                return;
            default:
                message.send_state = 0;
                qfaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
