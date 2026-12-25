package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nr7 implements Runnable {
    public final byte a;
    public final qs7 b;
    public final TLRPC.TL_chatFull c;

    public nr7(qs7 qs7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = qs7Var;
        this.c = tL_chatFull;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        qs7 qs7Var = this.b;
        switch (b) {
            case 0:
                v28 notificationCenter = qs7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, tL_chatFull, 0, bool, bool);
                return;
            default:
                v28 notificationCenter2 = qs7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, tL_chatFull, 0, bool2, bool2);
                return;
        }
    }
}
