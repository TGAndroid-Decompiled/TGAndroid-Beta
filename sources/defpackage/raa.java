package defpackage;

import org.telegram.tgnet.TLRPC;
public final class raa implements Runnable {
    public final byte a;
    public final nca b;
    public final TLRPC.Message c;
    public final int d;

    public raa(nca ncaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = ncaVar;
        this.c = message;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        nca ncaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                message.send_state = 2;
                ncaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                ncaVar.c0(message.id);
                int i2 = message.id;
                if (i == 0) {
                    z = false;
                }
                ncaVar.h0(i2, z);
                return;
            default:
                message.send_state = 0;
                ncaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
