package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ofa implements Runnable {
    public final byte a;
    public final oha b;
    public final TLRPC.Message c;
    public final int d;

    public ofa(oha ohaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = message;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        oha ohaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                message.send_state = 2;
                ohaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                ohaVar.c0(message.id);
                int i2 = message.id;
                if (i == 0) {
                    z = false;
                }
                ohaVar.h0(i2, z);
                return;
            default:
                message.send_state = 0;
                ohaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
