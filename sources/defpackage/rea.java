package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rea implements Runnable {
    public final byte a;
    public final nga b;
    public final TLRPC.Message c;
    public final int d;

    public rea(nga ngaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = ngaVar;
        this.c = message;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        nga ngaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                message.send_state = 2;
                ngaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                ngaVar.c0(message.id);
                int i2 = message.id;
                if (i == 0) {
                    z = false;
                }
                ngaVar.h0(i2, z);
                return;
            default:
                message.send_state = 0;
                ngaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
