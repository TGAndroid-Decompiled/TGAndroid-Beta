package defpackage;

import android.app.Activity;
public final class s2a extends rn3 {
    public final sl3 J0;
    public final Activity K0;
    public final zk3 L0;

    public s2a(zk3 zk3Var, Activity activity, sl3 sl3Var, int i, int i2, zd3 zd3Var, boolean z, sl3 sl3Var2, Activity activity2) {
        super(activity, sl3Var, i, i2, zd3Var, z);
        this.L0 = zk3Var;
        this.J0 = sl3Var2;
        this.K0 = activity2;
    }

    @Override
    public final void f() {
        s1a s1aVar;
        int i = this.C0;
        super.f();
        zk3 zk3Var = this.L0;
        if (!zk3Var.L0 && (s1aVar = zk3Var.b0) != null) {
            s1aVar.z0(0);
            zk3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        zk3Var.c0.e(false, false);
    }
}
