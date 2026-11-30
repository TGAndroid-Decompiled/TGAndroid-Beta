package defpackage;

import android.app.Activity;
public final class sz9 extends dm3 {
    public final dk3 J0;
    public final Activity K0;
    public final kj3 L0;

    public sz9(kj3 kj3Var, Activity activity, dk3 dk3Var, int i, int i2, ic3 ic3Var, boolean z, dk3 dk3Var2, Activity activity2) {
        super(activity, dk3Var, i, i2, ic3Var, z);
        this.L0 = kj3Var;
        this.J0 = dk3Var2;
        this.K0 = activity2;
    }

    @Override
    public final void f() {
        ry9 ry9Var;
        int i = this.C0;
        super.f();
        kj3 kj3Var = this.L0;
        if (!kj3Var.L0 && (ry9Var = kj3Var.b0) != null) {
            ry9Var.y0(0);
            kj3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        kj3Var.c0.e(false, false);
    }
}
