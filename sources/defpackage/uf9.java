package defpackage;

import android.app.Activity;
public final class uf9 implements Runnable {
    public final byte a;
    public final ov1 b;
    public final Activity c;
    public final vsb d;
    public final z77 e;

    public uf9(ov1 ov1Var, Activity activity, vsb vsbVar, z77 z77Var, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = activity;
        this.d = vsbVar;
        this.e = z77Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z77 z77Var = this.e;
        vsb vsbVar = this.d;
        Activity activity = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                p31.b0(ov1Var).c(gl.O2(ue6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 3), vsbVar)).j();
                ov1Var.Za(z77Var);
                ov1Var.bb(z77Var);
                return;
            case 1:
                p31.b0(ov1Var).c(gl.O2(ue6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 2), vsbVar)).j();
                ov1Var.Za(z77Var);
                ov1Var.bb(z77Var);
                return;
            default:
                p31.b0(ov1Var).c(gl.O2(ue6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 4), vsbVar)).j();
                ov1Var.Za(z77Var);
                ov1Var.bb(z77Var);
                return;
        }
    }
}
