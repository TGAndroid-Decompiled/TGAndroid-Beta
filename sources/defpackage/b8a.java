package defpackage;

import android.app.Activity;
public final class b8a extends mo3 {
    public final om3 J0;
    public final Activity K0;
    public final ul3 L0;

    public b8a(ul3 ul3Var, Activity activity, om3 om3Var, int i, int i2, qe3 qe3Var, boolean z, om3 om3Var2, Activity activity2) {
        super(activity, om3Var, i, i2, qe3Var, z);
        this.L0 = ul3Var;
        this.J0 = om3Var2;
        this.K0 = activity2;
    }

    @Override
    public final void f() {
        r6a r6aVar;
        int i = this.C0;
        super.f();
        ul3 ul3Var = this.L0;
        if (!ul3Var.L0 && (r6aVar = ul3Var.b0) != null) {
            r6aVar.B0(0);
            ul3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        ul3Var.c0.e(false, false);
    }
}
