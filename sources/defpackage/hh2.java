package defpackage;

import org.telegram.ui.ActionBar.e;
public final class hh2 implements Runnable {
    public final byte a;
    public final yh2 b;

    public hh2(yh2 yh2Var, byte b) {
        this.a = b;
        this.b = yh2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yh2 yh2Var = this.b;
        switch (b) {
            case 0:
                yh2Var.p1.f();
                return;
            case 1:
                yh2Var.y0(true);
                return;
            case 2:
                zw1 zw1Var = yh2Var.t1;
                e l0 = njb.l0(zw1Var.getMessagesController().M0(Long.valueOf(-zw1Var.a())), true);
                ?? obj = new Object();
                obj.a = true;
                l0.setResourceProvider(zw1Var.getResourceProvider());
                obj.c = new vc((byte) 23);
                obj.d = new hh2(yh2Var, (byte) 3);
                obj.b = new hh2(yh2Var, (byte) 4);
                obj.e = true;
                yh2Var.P1 = l0;
                zw1Var.showAsSheet(l0, obj);
                return;
            case 3:
                yh2Var.D0();
                return;
            case 4:
                yh2Var.P1 = null;
                return;
            case 5:
                yh2Var.D0();
                return;
            case 6:
                yh2Var.P1 = null;
                return;
            default:
                yh2Var.M1.c(yh2Var.y1);
                return;
        }
    }
}
