package defpackage;

import android.view.ViewGroup;
public final class g38 extends dg9 {
    public x77 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.b() == 0) {
            return false;
        }
        return this.c.D(fh9Var);
    }

    @Override
    public final int b() {
        x77 x77Var = this.c;
        int K = x77Var.K();
        x77Var.N0 = K;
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
    public final void t(fh9 fh9Var, int i) {
        if (i > 0) {
            this.c.t(fh9Var, i - 1);
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            wb wbVar = new wb((byte) 23, viewGroup.getContext(), this);
            this.e = wbVar;
            return new fh9(wbVar);
        }
        return this.c.x(viewGroup, i);
    }
}
