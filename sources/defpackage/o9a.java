package defpackage;

import org.telegram.tgnet.TLRPC;
public final class o9a implements Runnable {
    public final byte a;
    public final kba b;
    public final TLRPC.Message c;
    public final int d;

    public o9a(kba kbaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = kbaVar;
        this.c = message;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        kba kbaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                message.send_state = 2;
                kbaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                kbaVar.c0(message.id);
                int i2 = message.id;
                if (i == 0) {
                    z = false;
                }
                kbaVar.h0(i2, z);
                return;
            default:
                message.send_state = 0;
                kbaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
