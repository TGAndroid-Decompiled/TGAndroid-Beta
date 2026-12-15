package defpackage;

import android.view.ViewGroup;
public final class j38 extends fg9 {
    public z77 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(hh9 hh9Var) {
        if (hh9Var.b() == 0) {
            return false;
        }
        return this.c.D(hh9Var);
    }

    @Override
    public final int b() {
        z77 z77Var = this.c;
        int K = z77Var.K();
        z77Var.N0 = K;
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
    public final void t(hh9 hh9Var, int i) {
        if (i > 0) {
            this.c.t(hh9Var, i - 1);
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            wb wbVar = new wb((byte) 23, viewGroup.getContext(), this);
            this.e = wbVar;
            return new hh9(wbVar);
        }
        return this.c.x(viewGroup, i);
    }
}
