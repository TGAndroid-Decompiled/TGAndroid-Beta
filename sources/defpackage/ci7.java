package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ci7 implements Runnable {
    public final byte a;
    public final ak7 b;
    public final TLRPC.TL_chatFull c;

    public ci7(ak7 ak7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = ak7Var;
        this.c = tL_chatFull;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        ak7 ak7Var = this.b;
        switch (b) {
            case 0:
                rt7 notificationCenter = ak7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, tL_chatFull, 0, bool, bool);
                return;
            default:
                rt7 notificationCenter2 = ak7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, tL_chatFull, 0, bool2, bool2);
                return;
        }
    }
}
