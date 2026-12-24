package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bs7 implements Runnable {
    public final byte a;
    public final et7 b;
    public final TLRPC.TL_chatFull c;

    public bs7(et7 et7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = et7Var;
        this.c = tL_chatFull;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        et7 et7Var = this.b;
        switch (b) {
            case 0:
                j38 notificationCenter = et7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, tL_chatFull, 0, bool, bool);
                return;
            default:
                j38 notificationCenter2 = et7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, tL_chatFull, 0, bool2, bool2);
                return;
        }
    }
}
