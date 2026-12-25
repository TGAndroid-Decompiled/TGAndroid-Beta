package defpackage;

import android.app.Activity;
public final class lea extends cs3 {
    public final eq3 M0;
    public final Activity N0;
    public final lp3 O0;

    public lea(lp3 lp3Var, Activity activity, eq3 eq3Var, int i, int i2, rh3 rh3Var, boolean z, eq3 eq3Var2, Activity activity2) {
        super(activity, eq3Var, i, i2, rh3Var, z);
        this.O0 = lp3Var;
        this.M0 = eq3Var2;
        this.N0 = activity2;
    }

    @Override
    public final void f() {
        bda bdaVar;
        int i = this.F0;
        super.f();
        lp3 lp3Var = this.O0;
        if (!lp3Var.O0 && (bdaVar = lp3Var.e0) != null) {
            bdaVar.B0(0);
            lp3Var.O0 = true;
        }
        if (b() != 0 || i == 0 || this.H0 > 0) {
            return;
        }
        lp3Var.f0.e(false, false);
    }
}
