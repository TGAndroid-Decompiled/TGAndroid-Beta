package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ii2 implements Runnable {
    public final byte a;
    public final aj2 b;

    public ii2(aj2 aj2Var, byte b) {
        this.a = b;
        this.b = aj2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aj2 aj2Var = this.b;
        switch (b) {
            case 0:
                aj2Var.p1.f();
                return;
            case 1:
                aj2Var.A0(true);
                return;
            case 2:
                wx1 wx1Var = aj2Var.t1;
                e l0 = mkb.l0(wx1Var.getMessagesController().O0(Long.valueOf(-wx1Var.a())), true);
                ?? obj = new Object();
                obj.a = true;
                l0.setResourceProvider(wx1Var.getResourceProvider());
                obj.c = new wd((byte) 23);
                obj.d = new ii2(aj2Var, (byte) 3);
                obj.b = new ii2(aj2Var, (byte) 4);
                obj.e = true;
                aj2Var.P1 = l0;
                wx1Var.showAsSheet(l0, obj);
                return;
            case 3:
                aj2Var.E0();
                return;
            case 4:
                aj2Var.P1 = null;
                return;
            case 5:
                aj2Var.E0();
                return;
            case 6:
                aj2Var.P1 = null;
                return;
            default:
                aj2Var.M1.c(aj2Var.y1);
                return;
        }
    }
}
