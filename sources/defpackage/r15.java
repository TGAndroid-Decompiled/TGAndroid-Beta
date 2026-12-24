package defpackage;

import android.graphics.Color;
public final class r15 implements im0 {
    public float a = 1.0f;
    public Object b;

    public r15(vm0 vm0Var) {
        this.b = vm0Var;
    }

    @Override
    public final int H0() {
        return 0;
    }

    @Override
    public final int P0() {
        vm0 vm0Var = (vm0) this.b;
        return vm0Var.a(vm0Var.d);
    }

    @Override
    public final int P1() {
        vm0 vm0Var = (vm0) this.b;
        int a = vm0Var.a(vm0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return fp2.p(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }

    @Override
    public final float S0() {
        return ((vm0) this.b).r;
    }

    @Override
    public final float T0() {
        return ((vm0) this.b).n;
    }

    @Override
    public final int j() {
        vm0 vm0Var = (vm0) this.b;
        return vm0Var.a(vm0Var.e);
    }

    @Override
    public final int r0() {
        vm0 vm0Var = (vm0) this.b;
        return vm0Var.a(vm0Var.c);
    }

    @Override
    public final float x1() {
        return 0.0f;
    }

    @Override
    public final int y1() {
        return 0;
    }
}
