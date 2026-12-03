package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gba implements Runnable {
    public final byte a;
    public final cda b;
    public final TLRPC.Message c;
    public final int d;

    public gba(cda cdaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = cdaVar;
        this.c = message;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        cda cdaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                message.send_state = 2;
                cdaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                cdaVar.c0(message.id);
                int i2 = message.id;
                if (i == 0) {
                    z = false;
                }
                cdaVar.h0(i2, z);
                return;
            default:
                message.send_state = 0;
                cdaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
