package defpackage;

import android.graphics.Color;
public final class i15 implements jm0 {
    public float a;
    public final Object b;

    public i15(xm0 xm0Var) {
        this.a = 1.0f;
        this.b = xm0Var;
    }

    @Override
    public final int A0() {
        xm0 xm0Var = (xm0) this.b;
        return xm0Var.a(xm0Var.d);
    }

    @Override
    public final float J0() {
        return ((xm0) this.b).r;
    }

    @Override
    public final float K0() {
        return ((xm0) this.b).n;
    }

    @Override
    public final int K1() {
        xm0 xm0Var = (xm0) this.b;
        return xm0Var.a(xm0Var.e);
    }

    @Override
    public final int M() {
        xm0 xm0Var = (xm0) this.b;
        return xm0Var.a(xm0Var.c);
    }

    @Override
    public final float c1() {
        return 0.0f;
    }

    @Override
    public final int g1() {
        return 0;
    }

    @Override
    public final int h1() {
        xm0 xm0Var = (xm0) this.b;
        int a = xm0Var.a(xm0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return hp2.o(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }

    @Override
    public final int j0() {
        return 0;
    }

    public i15(kq5 kq5Var, float f) {
        this.b = kq5Var;
        this.a = f;
    }
}
