package defpackage;

import android.graphics.Color;
public final class m65 implements wn0 {
    public float a = 1.0f;
    public Object b;

    public m65(jo0 jo0Var) {
        this.b = jo0Var;
    }

    @Override
    public final int E1() {
        jo0 jo0Var = (jo0) this.b;
        int a = jo0Var.a(jo0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return gr2.p(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }

    @Override
    public final int G0() {
        jo0 jo0Var = (jo0) this.b;
        return jo0Var.a(jo0Var.d);
    }

    @Override
    public final float J0() {
        return ((jo0) this.b).r;
    }

    @Override
    public final float K0() {
        return ((jo0) this.b).n;
    }

    @Override
    public final int l() {
        jo0 jo0Var = (jo0) this.b;
        return jo0Var.a(jo0Var.e);
    }

    @Override
    public final int m0() {
        jo0 jo0Var = (jo0) this.b;
        return jo0Var.a(jo0Var.c);
    }

    @Override
    public final float o1() {
        return 0.0f;
    }

    @Override
    public final int p1() {
        return 0;
    }

    @Override
    public final int z0() {
        return 0;
    }
}
