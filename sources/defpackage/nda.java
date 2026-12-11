package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nda implements Runnable {
    public final byte a;
    public final ifa b;
    public final TLRPC.Message c;
    public final int d;

    public nda(ifa ifaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = ifaVar;
        this.c = message;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        ifa ifaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                message.send_state = 2;
                ifaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                ifaVar.c0(message.id);
                int i2 = message.id;
                if (i == 0) {
                    z = false;
                }
                ifaVar.h0(i2, z);
                return;
            default:
                message.send_state = 0;
                ifaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
