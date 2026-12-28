package defpackage;

import android.app.Activity;
public final class i5a extends xo3 {
    public final zm3 M0;
    public final Activity N0;
    public final hm3 O0;

    public i5a(hm3 hm3Var, Activity activity, zm3 zm3Var, int i, int i2, qe3 qe3Var, boolean z, zm3 zm3Var2, Activity activity2) {
        super(activity, zm3Var, i, i2, qe3Var, z);
        this.O0 = hm3Var;
        this.M0 = zm3Var2;
        this.N0 = activity2;
    }

    @Override
    public final void f() {
        sc8 sc8Var;
        int i = this.F0;
        super.f();
        hm3 hm3Var = this.O0;
        if (!hm3Var.O0 && (sc8Var = hm3Var.e0) != null) {
            sc8Var.B0(0);
            hm3Var.O0 = true;
        }
        if (b() != 0 || i == 0 || this.H0 > 0) {
            return;
        }
        hm3Var.f0.e(false, false);
    }
}
