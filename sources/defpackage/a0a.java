package defpackage;

import android.app.Activity;
public final class a0a extends an3 {
    public final bl3 J0;
    public final Activity K0;
    public final hk3 L0;

    public a0a(hk3 hk3Var, Activity activity, bl3 bl3Var, int i, int i2, hd3 hd3Var, boolean z, bl3 bl3Var2, Activity activity2) {
        super(activity, bl3Var, i, i2, hd3Var, z);
        this.L0 = hk3Var;
        this.J0 = bl3Var2;
        this.K0 = activity2;
    }

    @Override
    public final void f() {
        az9 az9Var;
        int i = this.C0;
        super.f();
        hk3 hk3Var = this.L0;
        if (!hk3Var.L0 && (az9Var = hk3Var.b0) != null) {
            az9Var.x0(0);
            hk3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        hk3Var.c0.e(false, false);
    }
}
