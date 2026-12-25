package defpackage;

import android.view.View;
public final class cl1 implements View.OnClickListener {
    public final byte a;
    public final jl1 b;

    public cl1(jl1 jl1Var, byte b) {
        this.a = b;
        this.b = jl1Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        jl1 jl1Var = this.b;
        switch (b) {
            case 0:
                jl1Var.m0(view);
                return;
            case 1:
                i06 i06Var = jl1Var.w;
                if (jl1Var.y != null) {
                    z = true;
                } else {
                    z = false;
                }
                i06Var.n(z, new zk1(jl1Var, (byte) 1), new n1(jl1Var, (byte) 11), 0);
                jl1Var.N.I(0);
                jl1Var.N.L(43);
                jl1Var.h.d();
                return;
            case 2:
                if (!jl1Var.n0) {
                    jl1Var.r0();
                    return;
                } else if (jl1Var.e0) {
                    jl1Var.e0 = false;
                    jl1Var.t0();
                    return;
                } else {
                    return;
                }
            default:
                if (!jl1Var.e0) {
                    jl1Var.e0 = true;
                    jl1Var.t0();
                    return;
                }
                return;
        }
    }
}
