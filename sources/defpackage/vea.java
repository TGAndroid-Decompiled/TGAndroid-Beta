package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vea implements Runnable {
    public final byte a;
    public final rga b;
    public final TLRPC.Message c;
    public final int d;

    public vea(rga rgaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = rgaVar;
        this.c = message;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        rga rgaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                message.send_state = 2;
                rgaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                rgaVar.c0(message.id);
                int i2 = message.id;
                if (i == 0) {
                    z = false;
                }
                rgaVar.h0(i2, z);
                return;
            default:
                message.send_state = 0;
                rgaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
