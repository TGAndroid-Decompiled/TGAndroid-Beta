package defpackage;

import android.view.ViewGroup;
public final class o38 extends jf9 {
    public x77 c;
    public Integer d;
    public ub e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.b() == 0) {
            return false;
        }
        return this.c.D(kg9Var);
    }

    @Override
    public final int b() {
        x77 x77Var = this.c;
        int K = x77Var.K();
        x77Var.Q0 = K;
        return K + 1;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        if (i > 0) {
            this.c.t(kg9Var, i - 1);
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            ub ubVar = new ub((byte) 24, viewGroup.getContext(), this);
            this.e = ubVar;
            return new kg9(ubVar);
        }
        return this.c.x(viewGroup, i);
    }
}
