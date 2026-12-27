package defpackage;

import org.telegram.ui.ActionBar.e;
public final class bi2 implements Runnable {
    public final byte a;
    public final ti2 b;

    public bi2(ti2 ti2Var, byte b) {
        this.a = b;
        this.b = ti2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ti2 ti2Var = this.b;
        switch (b) {
            case 0:
                ti2Var.p1.f();
                return;
            case 1:
                ti2Var.A0(true);
                return;
            case 2:
                rx1 rx1Var = ti2Var.t1;
                e m0 = elb.m0(rx1Var.getMessagesController().O0(Long.valueOf(-rx1Var.a())), true);
                ?? obj = new Object();
                obj.a = true;
                m0.setResourceProvider(rx1Var.getResourceProvider());
                obj.c = new wd((byte) 23);
                obj.d = new bi2(ti2Var, (byte) 3);
                obj.b = new bi2(ti2Var, (byte) 4);
                obj.e = true;
                ti2Var.P1 = m0;
                rx1Var.showAsSheet(m0, obj);
                return;
            case 3:
                ti2Var.E0();
                return;
            case 4:
                ti2Var.P1 = null;
                return;
            case 5:
                ti2Var.E0();
                return;
            case 6:
                ti2Var.P1 = null;
                return;
            default:
                ti2Var.M1.c(ti2Var.y1);
                return;
        }
    }
}
