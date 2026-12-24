package defpackage;

import android.app.Activity;
public final class lfa extends es3 {
    public final gq3 M0;
    public final Activity N0;
    public final np3 O0;

    public lfa(np3 np3Var, Activity activity, gq3 gq3Var, int i, int i2, th3 th3Var, boolean z, gq3 gq3Var2, Activity activity2) {
        super(activity, gq3Var, i, i2, th3Var, z);
        this.O0 = np3Var;
        this.M0 = gq3Var2;
        this.N0 = activity2;
    }

    @Override
    public final void f() {
        bea beaVar;
        int i = this.F0;
        super.f();
        np3 np3Var = this.O0;
        if (!np3Var.O0 && (beaVar = np3Var.e0) != null) {
            beaVar.B0(0);
            np3Var.O0 = true;
        }
        if (b() != 0 || i == 0 || this.H0 > 0) {
            return;
        }
        np3Var.f0.e(false, false);
    }
}
