package defpackage;

import android.graphics.Color;
public final class p65 implements zn0 {
    public float a;
    public final Object b;

    public p65(mo0 mo0Var) {
        this.a = 1.0f;
        this.b = mo0Var;
    }

    @Override
    public final int A1() {
        mo0 mo0Var = (mo0) this.b;
        int a = mo0Var.a(mo0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return mr2.p(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }

    @Override
    public final int E0() {
        mo0 mo0Var = (mo0) this.b;
        return mo0Var.a(mo0Var.d);
    }

    @Override
    public final float I0() {
        return ((mo0) this.b).r;
    }

    @Override
    public final float J0() {
        return ((mo0) this.b).n;
    }

    @Override
    public final int i() {
        mo0 mo0Var = (mo0) this.b;
        return mo0Var.a(mo0Var.e);
    }

    @Override
    public final int j0() {
        mo0 mo0Var = (mo0) this.b;
        return mo0Var.a(mo0Var.c);
    }

    @Override
    public final float k1() {
        return 0.0f;
    }

    @Override
    public final int l1() {
        return 0;
    }

    @Override
    public final int x0() {
        return 0;
    }

    public p65(hw5 hw5Var, float f) {
        this.b = hw5Var;
        this.a = f;
    }
}
