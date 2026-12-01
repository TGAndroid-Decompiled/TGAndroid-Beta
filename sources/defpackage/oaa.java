package defpackage;

import org.telegram.tgnet.TLRPC;
public final class oaa implements Runnable {
    public final byte a;
    public final kca b;
    public final TLRPC.Message c;
    public final int d;

    public oaa(kca kcaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = kcaVar;
        this.c = message;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        kca kcaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                message.send_state = 2;
                kcaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                kcaVar.c0(message.id);
                int i2 = message.id;
                if (i == 0) {
                    z = false;
                }
                kcaVar.h0(i2, z);
                return;
            default:
                message.send_state = 0;
                kcaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
