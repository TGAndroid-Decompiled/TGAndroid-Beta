package defpackage;

import android.app.Activity;
public final class e7a extends yo3 {
    public final an3 M0;
    public final Activity N0;
    public final im3 O0;

    public e7a(im3 im3Var, Activity activity, an3 an3Var, int i, int i2, re3 re3Var, boolean z, an3 an3Var2, Activity activity2) {
        super(activity, an3Var, i, i2, re3Var, z);
        this.O0 = im3Var;
        this.M0 = an3Var2;
        this.N0 = activity2;
    }

    @Override
    public final void f() {
        le8 le8Var;
        int i = this.F0;
        super.f();
        im3 im3Var = this.O0;
        if (!im3Var.O0 && (le8Var = im3Var.e0) != null) {
            le8Var.B0(0);
            im3Var.O0 = true;
        }
        if (b() != 0 || i == 0 || this.H0 > 0) {
            return;
        }
        im3Var.f0.e(false, false);
    }
}
