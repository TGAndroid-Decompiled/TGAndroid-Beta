package defpackage;

import android.graphics.Color;
public final class p05 implements jm0 {
    public float a;
    public final Object b;

    public p05(xm0 xm0Var) {
        this.a = 1.0f;
        this.b = xm0Var;
    }

    @Override
    public final int F0() {
        xm0 xm0Var = (xm0) this.b;
        return xm0Var.a(xm0Var.d);
    }

    @Override
    public final int F1() {
        xm0 xm0Var = (xm0) this.b;
        int a = xm0Var.a(xm0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return vo2.o(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }

    @Override
    public final float H0() {
        return ((xm0) this.b).r;
    }

    @Override
    public final float J0() {
        return ((xm0) this.b).n;
    }

    @Override
    public final int U() {
        xm0 xm0Var = (xm0) this.b;
        return xm0Var.a(xm0Var.c);
    }

    @Override
    public final int b2() {
        xm0 xm0Var = (xm0) this.b;
        return xm0Var.a(xm0Var.e);
    }

    @Override
    public final float r1() {
        return 0.0f;
    }

    @Override
    public final int s1() {
        return 0;
    }

    @Override
    public final int t0() {
        return 0;
    }

    public p05(mp5 mp5Var, float f) {
        this.b = mp5Var;
        this.a = f;
    }
}
