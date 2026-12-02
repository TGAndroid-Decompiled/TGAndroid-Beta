package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qh7 implements Runnable {
    public final byte a;
    public final pj7 b;
    public final TLRPC.TL_chatFull c;

    public qh7(pj7 pj7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = pj7Var;
        this.c = tL_chatFull;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        pj7 pj7Var = this.b;
        switch (b) {
            case 0:
                es7 notificationCenter = pj7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(31, tL_chatFull, 0, bool, bool);
                return;
            default:
                es7 notificationCenter2 = pj7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(31, tL_chatFull, 0, bool2, bool2);
                return;
        }
    }
}
