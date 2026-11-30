package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ge2 implements Runnable {
    public final byte a;
    public final xe2 b;

    public ge2(xe2 xe2Var, byte b) {
        this.a = b;
        this.b = xe2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xe2 xe2Var = this.b;
        switch (b) {
            case 0:
                xe2Var.q1.f();
                return;
            case 1:
                xe2Var.F0(true);
                return;
            case 2:
                cv1 cv1Var = xe2Var.u1;
                e c0 = k4b.c0(cv1Var.getMessagesController().M0(Long.valueOf(-cv1Var.a())), true);
                ?? obj = new Object();
                obj.a = true;
                c0.setResourceProvider(cv1Var.getResourceProvider());
                obj.c = new jc((byte) 23);
                obj.d = new ge2(xe2Var, (byte) 3);
                obj.b = new ge2(xe2Var, (byte) 4);
                obj.e = true;
                xe2Var.Q1 = c0;
                cv1Var.showAsSheet(c0, obj);
                return;
            case 3:
                xe2Var.J0();
                return;
            case 4:
                xe2Var.Q1 = null;
                return;
            case 5:
                xe2Var.J0();
                return;
            case 6:
                xe2Var.Q1 = null;
                return;
            default:
                xe2Var.N1.c(xe2Var.z1);
                return;
        }
    }
}
