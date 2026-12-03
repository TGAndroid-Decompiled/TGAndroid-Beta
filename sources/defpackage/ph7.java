package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ph7 implements Runnable {
    public final byte a;
    public final oj7 b;
    public final TLRPC.TL_chatFull c;

    public ph7(oj7 oj7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = tL_chatFull;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                ds7 notificationCenter = oj7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(31, tL_chatFull, 0, bool, bool);
                return;
            default:
                ds7 notificationCenter2 = oj7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(31, tL_chatFull, 0, bool2, bool2);
                return;
        }
    }
}
