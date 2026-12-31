package defpackage;

import android.app.Activity;
public final class e1a extends in3 {
    public final jl3 M0;
    public final Activity N0;
    public final sk3 O0;

    public e1a(sk3 sk3Var, Activity activity, jl3 jl3Var, int i, int i2, ad3 ad3Var, boolean z, jl3 jl3Var2, Activity activity2) {
        super(activity, jl3Var, i, i2, ad3Var, z);
        this.O0 = sk3Var;
        this.M0 = jl3Var2;
        this.N0 = activity2;
    }

    @Override
    public final void f() {
        u98 u98Var;
        int i = this.F0;
        super.f();
        sk3 sk3Var = this.O0;
        if (!sk3Var.O0 && (u98Var = sk3Var.e0) != null) {
            u98Var.B0(0);
            sk3Var.O0 = true;
        }
        if (b() != 0 || i == 0 || this.H0 > 0) {
            return;
        }
        sk3Var.f0.e(false, false);
    }
}
