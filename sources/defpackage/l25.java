package defpackage;

import android.graphics.Color;
public final class l25 implements an0 {
    public float a;
    public final Object b;

    public l25(nn0 nn0Var) {
        this.a = 1.0f;
        this.b = nn0Var;
    }

    @Override
    public final int D0() {
        return 0;
    }

    @Override
    public final int M1() {
        nn0 nn0Var = (nn0) this.b;
        int a = nn0Var.a(nn0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return ro2.p(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }

    @Override
    public final int O0() {
        nn0 nn0Var = (nn0) this.b;
        return nn0Var.a(nn0Var.d);
    }

    @Override
    public final float Q0() {
        return ((nn0) this.b).r;
    }

    @Override
    public final float R0() {
        return ((nn0) this.b).n;
    }

    @Override
    public final int l() {
        nn0 nn0Var = (nn0) this.b;
        return nn0Var.a(nn0Var.e);
    }

    @Override
    public final int l0() {
        nn0 nn0Var = (nn0) this.b;
        return nn0Var.a(nn0Var.c);
    }

    @Override
    public final float u1() {
        return 0.0f;
    }

    @Override
    public final int v1() {
        return 0;
    }

    public l25(nq5 nq5Var, float f) {
        this.b = nq5Var;
        this.a = f;
    }
}
