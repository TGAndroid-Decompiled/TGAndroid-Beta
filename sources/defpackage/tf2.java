package defpackage;

import org.telegram.ui.ActionBar.e;
public final class tf2 implements Runnable {
    public final byte a;
    public final ig2 b;

    public tf2(ig2 ig2Var, byte b) {
        this.a = b;
        this.b = ig2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ig2 ig2Var = this.b;
        switch (b) {
            case 0:
                ig2Var.p1.f();
                return;
            case 1:
                ig2Var.A0(true);
                return;
            case 2:
                yv1 yv1Var = ig2Var.t1;
                e m0 = sbb.m0(yv1Var.getMessagesController().O0(Long.valueOf(-yv1Var.a())), true);
                ?? obj = new Object();
                obj.a = true;
                m0.setResourceProvider(yv1Var.getResourceProvider());
                obj.c = new sd((byte) 23);
                obj.d = new tf2(ig2Var, (byte) 3);
                obj.b = new tf2(ig2Var, (byte) 4);
                obj.e = true;
                ig2Var.P1 = m0;
                yv1Var.showAsSheet(m0, obj);
                return;
            case 3:
                ig2Var.E0();
                return;
            case 4:
                ig2Var.P1 = null;
                return;
            case 5:
                ig2Var.E0();
                return;
            case 6:
                ig2Var.P1 = null;
                return;
            default:
                ig2Var.M1.c(ig2Var.y1);
                return;
        }
    }
}
