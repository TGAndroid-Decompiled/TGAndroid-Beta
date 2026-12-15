package defpackage;

import android.view.ViewGroup;
public final class f38 extends cg9 {
    public w77 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.b() == 0) {
            return false;
        }
        return this.c.D(eh9Var);
    }

    @Override
    public final int b() {
        w77 w77Var = this.c;
        int K = w77Var.K();
        w77Var.N0 = K;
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
    public final void t(eh9 eh9Var, int i) {
        if (i > 0) {
            this.c.t(eh9Var, i - 1);
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            wb wbVar = new wb((byte) 23, viewGroup.getContext(), this);
            this.e = wbVar;
            return new eh9(wbVar);
        }
        return this.c.x(viewGroup, i);
    }
}
