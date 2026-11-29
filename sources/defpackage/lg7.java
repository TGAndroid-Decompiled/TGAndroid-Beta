package defpackage;

import org.telegram.tgnet.TLRPC;
public final class lg7 implements Runnable {
    public final byte a;
    public final nh7 b;
    public final TLRPC.TL_chatFull c;

    public lg7(nh7 nh7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = nh7Var;
        this.c = tL_chatFull;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        nh7 nh7Var = this.b;
        switch (b) {
            case 0:
                op7 notificationCenter = nh7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(31, tL_chatFull, 0, bool, bool);
                return;
            default:
                op7 notificationCenter2 = nh7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(31, tL_chatFull, 0, bool2, bool2);
                return;
        }
    }
}
