package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vr7 implements Runnable {
    public final byte a;
    public final at7 b;
    public final TLRPC.TL_chatFull c;

    public vr7(at7 at7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = at7Var;
        this.c = tL_chatFull;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        at7 at7Var = this.b;
        switch (b) {
            case 0:
                e38 notificationCenter = at7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, tL_chatFull, 0, bool, bool);
                return;
            default:
                e38 notificationCenter2 = at7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, tL_chatFull, 0, bool2, bool2);
                return;
        }
    }
}
