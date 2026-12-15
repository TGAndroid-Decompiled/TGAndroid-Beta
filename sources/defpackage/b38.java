package defpackage;

import android.view.ViewGroup;
public final class b38 extends zf9 {
    public t77 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.b() == 0) {
            return false;
        }
        return this.c.D(bh9Var);
    }

    @Override
    public final int b() {
        t77 t77Var = this.c;
        int K = t77Var.K();
        t77Var.N0 = K;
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
    public final void t(bh9 bh9Var, int i) {
        if (i > 0) {
            this.c.t(bh9Var, i - 1);
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            wb wbVar = new wb((byte) 23, viewGroup.getContext(), this);
            this.e = wbVar;
            return new bh9(wbVar);
        }
        return this.c.x(viewGroup, i);
    }
}
