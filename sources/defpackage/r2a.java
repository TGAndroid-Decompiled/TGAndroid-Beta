package defpackage;

import android.app.Activity;
public final class r2a extends qn3 {
    public final rl3 J0;
    public final Activity K0;
    public final yk3 L0;

    public r2a(yk3 yk3Var, Activity activity, rl3 rl3Var, int i, int i2, yd3 yd3Var, boolean z, rl3 rl3Var2, Activity activity2) {
        super(activity, rl3Var, i, i2, yd3Var, z);
        this.L0 = yk3Var;
        this.J0 = rl3Var2;
        this.K0 = activity2;
    }

    @Override
    public final void f() {
        r1a r1aVar;
        int i = this.C0;
        super.f();
        yk3 yk3Var = this.L0;
        if (!yk3Var.L0 && (r1aVar = yk3Var.b0) != null) {
            r1aVar.z0(0);
            yk3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        yk3Var.c0.e(false, false);
    }
}
