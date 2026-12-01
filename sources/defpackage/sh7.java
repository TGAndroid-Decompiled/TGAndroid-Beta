package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sh7 implements Runnable {
    public final byte a;
    public final ui7 b;
    public final TLRPC.TL_chatFull c;

    public sh7(ui7 ui7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = ui7Var;
        this.c = tL_chatFull;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        ui7 ui7Var = this.b;
        switch (b) {
            case 0:
                kr7 notificationCenter = ui7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(31, tL_chatFull, 0, bool, bool);
                return;
            default:
                kr7 notificationCenter2 = ui7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(31, tL_chatFull, 0, bool2, bool2);
                return;
        }
    }
}
