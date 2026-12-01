package defpackage;

import android.view.ViewGroup;
public final class bz7 extends sb9 {
    public w47 c;
    public Integer d;
    public sb e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.b() == 0) {
            return false;
        }
        return this.c.D(yc9Var);
    }

    @Override
    public final int b() {
        w47 w47Var = this.c;
        int K = w47Var.K();
        w47Var.N0 = K;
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
    public final void t(yc9 yc9Var, int i) {
        if (i > 0) {
            this.c.t(yc9Var, i - 1);
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            sb sbVar = new sb((byte) 23, viewGroup.getContext(), this);
            this.e = sbVar;
            return new yc9(sbVar);
        }
        return this.c.x(viewGroup, i);
    }
}
