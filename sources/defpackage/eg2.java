package defpackage;

import org.telegram.ui.ActionBar.e;
public final class eg2 implements Runnable {
    public final byte a;
    public final vg2 b;

    public eg2(vg2 vg2Var, byte b) {
        this.a = b;
        this.b = vg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vg2 vg2Var = this.b;
        switch (b) {
            case 0:
                vg2Var.m1.f();
                return;
            case 1:
                vg2Var.z0(true);
                return;
            case 2:
                gw1 gw1Var = vg2Var.q1;
                e f0 = tbb.f0(gw1Var.getMessagesController().M0(Long.valueOf(-gw1Var.a())), true);
                ?? obj = new Object();
                obj.a = true;
                f0.setResourceProvider(gw1Var.getResourceProvider());
                obj.c = new vc((byte) 23);
                obj.d = new eg2(vg2Var, (byte) 3);
                obj.b = new eg2(vg2Var, (byte) 4);
                obj.e = true;
                vg2Var.M1 = f0;
                gw1Var.showAsSheet(f0, obj);
                return;
            case 3:
                vg2Var.D0();
                return;
            case 4:
                vg2Var.M1 = null;
                return;
            case 5:
                vg2Var.D0();
                return;
            case 6:
                vg2Var.M1 = null;
                return;
            default:
                vg2Var.J1.c(vg2Var.v1);
                return;
        }
    }
}
