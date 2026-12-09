package defpackage;

import android.graphics.Color;
public final class p05 implements im0 {
    public float a;
    public final Object b;

    public p05(wm0 wm0Var) {
        this.a = 1.0f;
        this.b = wm0Var;
    }

    @Override
    public final int C0() {
        wm0 wm0Var = (wm0) this.b;
        return wm0Var.a(wm0Var.d);
    }

    @Override
    public final int E1() {
        wm0 wm0Var = (wm0) this.b;
        int a = wm0Var.a(wm0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return vo2.o(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }

    @Override
    public final float G0() {
        return ((wm0) this.b).r;
    }

    @Override
    public final float I0() {
        return ((wm0) this.b).n;
    }

    @Override
    public final int U() {
        wm0 wm0Var = (wm0) this.b;
        return wm0Var.a(wm0Var.c);
    }

    @Override
    public final int Z1() {
        wm0 wm0Var = (wm0) this.b;
        return wm0Var.a(wm0Var.e);
    }

    @Override
    public final int p0() {
        return 0;
    }

    @Override
    public final float q1() {
        return 0.0f;
    }

    @Override
    public final int r1() {
        return 0;
    }

    public p05(np5 np5Var, float f) {
        this.b = np5Var;
        this.a = f;
    }
}
