package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pf7 implements Runnable {
    public final byte a;
    public final rg7 b;
    public final TLRPC.TL_chatFull c;

    public pf7(rg7 rg7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = rg7Var;
        this.c = tL_chatFull;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        rg7 rg7Var = this.b;
        switch (b) {
            case 0:
                ep7 notificationCenter = rg7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(31, tL_chatFull, 0, bool, bool);
                return;
            default:
                ep7 notificationCenter2 = rg7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(31, tL_chatFull, 0, bool2, bool2);
                return;
        }
    }
}
