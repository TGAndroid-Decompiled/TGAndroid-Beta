package defpackage;

import android.graphics.Color;
public final class l55 implements zm0 {
    public float a = 1.0f;
    public Object b;

    public l55(nn0 nn0Var) {
        this.b = nn0Var;
    }

    @Override
    public final int C1() {
        nn0 nn0Var = (nn0) this.b;
        int a = nn0Var.a(nn0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return lq2.o(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }

    @Override
    public final int G0() {
        nn0 nn0Var = (nn0) this.b;
        return nn0Var.a(nn0Var.d);
    }

    @Override
    public final float J0() {
        return ((nn0) this.b).r;
    }

    @Override
    public final float K0() {
        return ((nn0) this.b).n;
    }

    @Override
    public final int O() {
        nn0 nn0Var = (nn0) this.b;
        return nn0Var.a(nn0Var.c);
    }

    @Override
    public final int j() {
        nn0 nn0Var = (nn0) this.b;
        return nn0Var.a(nn0Var.e);
    }

    @Override
    public final float n1() {
        return 0.0f;
    }

    @Override
    public final int o1() {
        return 0;
    }

    @Override
    public final int z0() {
        return 0;
    }
}
