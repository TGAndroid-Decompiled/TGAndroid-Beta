package defpackage;

import org.telegram.ui.ActionBar.e;
public final class df2 implements Runnable {
    public final byte a;
    public final uf2 b;

    public df2(uf2 uf2Var, byte b) {
        this.a = b;
        this.b = uf2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uf2 uf2Var = this.b;
        switch (b) {
            case 0:
                uf2Var.q1.f();
                return;
            case 1:
                uf2Var.F0(true);
                return;
            case 2:
                zv1 zv1Var = uf2Var.u1;
                e e0 = q4b.e0(zv1Var.getMessagesController().N0(Long.valueOf(-zv1Var.a())), true);
                ?? obj = new Object();
                obj.a = true;
                e0.setResourceProvider(zv1Var.getResourceProvider());
                obj.c = new kd((byte) 23);
                obj.d = new df2(uf2Var, (byte) 3);
                obj.b = new df2(uf2Var, (byte) 4);
                obj.e = true;
                uf2Var.Q1 = e0;
                zv1Var.showAsSheet(e0, obj);
                return;
            case 3:
                uf2Var.J0();
                return;
            case 4:
                uf2Var.Q1 = null;
                return;
            case 5:
                uf2Var.J0();
                return;
            case 6:
                uf2Var.Q1 = null;
                return;
            default:
                uf2Var.N1.c(uf2Var.z1);
                return;
        }
    }
}
