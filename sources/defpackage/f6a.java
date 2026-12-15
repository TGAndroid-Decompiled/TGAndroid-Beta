package defpackage;

import android.app.Activity;
public final class f6a extends lo3 {
    public final om3 J0;
    public final Activity K0;
    public final vl3 L0;

    public f6a(vl3 vl3Var, Activity activity, om3 om3Var, int i, int i2, ve3 ve3Var, boolean z, om3 om3Var2, Activity activity2) {
        super(activity, om3Var, i, i2, ve3Var, z);
        this.L0 = vl3Var;
        this.J0 = om3Var2;
        this.K0 = activity2;
    }

    @Override
    public final void f() {
        zc9 zc9Var;
        int i = this.C0;
        super.f();
        vl3 vl3Var = this.L0;
        if (!vl3Var.L0 && (zc9Var = vl3Var.b0) != null) {
            zc9Var.A0(0);
            vl3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        vl3Var.c0.e(false, false);
    }
}
