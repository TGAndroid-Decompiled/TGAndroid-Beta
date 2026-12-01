package defpackage;

import android.app.Activity;
public final class c2a extends xm3 {
    public final yk3 J0;
    public final Activity K0;
    public final fk3 L0;

    public c2a(fk3 fk3Var, Activity activity, yk3 yk3Var, int i, int i2, fd3 fd3Var, boolean z, yk3 yk3Var2, Activity activity2) {
        super(activity, yk3Var, i, i2, fd3Var, z);
        this.L0 = fk3Var;
        this.J0 = yk3Var2;
        this.K0 = activity2;
    }

    @Override
    public final void f() {
        c1a c1aVar;
        int i = this.C0;
        super.f();
        fk3 fk3Var = this.L0;
        if (!fk3Var.L0 && (c1aVar = fk3Var.b0) != null) {
            c1aVar.z0(0);
            fk3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        fk3Var.c0.e(false, false);
    }
}
