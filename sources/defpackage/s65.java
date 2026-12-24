package defpackage;

import android.graphics.Color;
public final class s65 implements ao0 {
    public float a = 1.0f;
    public Object b;

    public s65(no0 no0Var) {
        this.b = no0Var;
    }

    @Override
    public final int B1() {
        no0 no0Var = (no0) this.b;
        int a = no0Var.a(no0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return or2.p(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }

    @Override
    public final int F0() {
        no0 no0Var = (no0) this.b;
        return no0Var.a(no0Var.d);
    }

    @Override
    public final float J0() {
        return ((no0) this.b).r;
    }

    @Override
    public final float K0() {
        return ((no0) this.b).n;
    }

    @Override
    public final int i() {
        no0 no0Var = (no0) this.b;
        return no0Var.a(no0Var.e);
    }

    @Override
    public final int k0() {
        no0 no0Var = (no0) this.b;
        return no0Var.a(no0Var.c);
    }

    @Override
    public final float l1() {
        return 0.0f;
    }

    @Override
    public final int m1() {
        return 0;
    }

    @Override
    public final int y0() {
        return 0;
    }
}
