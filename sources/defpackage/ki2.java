package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ki2 implements Runnable {
    public final byte a;
    public final cj2 b;

    public ki2(cj2 cj2Var, byte b) {
        this.a = b;
        this.b = cj2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cj2 cj2Var = this.b;
        switch (b) {
            case 0:
                cj2Var.p1.f();
                return;
            case 1:
                cj2Var.A0(true);
                return;
            case 2:
                yx1 yx1Var = cj2Var.t1;
                e l0 = llb.l0(yx1Var.getMessagesController().N0(Long.valueOf(-yx1Var.a())), true);
                ?? obj = new Object();
                obj.a = true;
                l0.setResourceProvider(yx1Var.getResourceProvider());
                obj.c = new wd((byte) 23);
                obj.d = new ki2(cj2Var, (byte) 3);
                obj.b = new ki2(cj2Var, (byte) 4);
                obj.e = true;
                cj2Var.P1 = l0;
                yx1Var.showAsSheet(l0, obj);
                return;
            case 3:
                cj2Var.E0();
                return;
            case 4:
                cj2Var.P1 = null;
                return;
            case 5:
                cj2Var.E0();
                return;
            case 6:
                cj2Var.P1 = null;
                return;
            default:
                cj2Var.M1.c(cj2Var.y1);
                return;
        }
    }
}
