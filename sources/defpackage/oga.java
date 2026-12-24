package defpackage;

import org.telegram.tgnet.TLRPC;
public final class oga implements Runnable {
    public final byte a;
    public final pia b;
    public final TLRPC.Message c;
    public final int d;

    public oga(pia piaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = piaVar;
        this.c = message;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        pia piaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                message.send_state = 2;
                piaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                piaVar.c0(message.id);
                int i2 = message.id;
                if (i == 0) {
                    z = false;
                }
                piaVar.h0(i2, z);
                return;
            default:
                message.send_state = 0;
                piaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
