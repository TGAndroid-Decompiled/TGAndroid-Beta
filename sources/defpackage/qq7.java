package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qq7 implements Runnable {
    public final byte a;
    public final sr7 b;
    public final TLRPC.TL_chatFull c;

    public qq7(sr7 sr7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = sr7Var;
        this.c = tL_chatFull;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        sr7 sr7Var = this.b;
        switch (b) {
            case 0:
                v18 notificationCenter = sr7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, tL_chatFull, 0, bool, bool);
                return;
            default:
                v18 notificationCenter2 = sr7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, tL_chatFull, 0, bool2, bool2);
                return;
        }
    }
}
