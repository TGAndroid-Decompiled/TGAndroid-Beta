package defpackage;

import org.telegram.tgnet.TLRPC;
public final class hba implements Runnable {
    public final byte a;
    public final dda b;
    public final TLRPC.Message c;
    public final int d;

    public hba(dda ddaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = ddaVar;
        this.c = message;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        dda ddaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                message.send_state = 2;
                ddaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                ddaVar.c0(message.id);
                int i2 = message.id;
                if (i == 0) {
                    z = false;
                }
                ddaVar.h0(i2, z);
                return;
            default:
                message.send_state = 0;
                ddaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
