package defpackage;

import android.view.ViewGroup;
public final class ma8 extends tn9 {
    public ne7 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.b() == 0) {
            return false;
        }
        return this.c.D(vo9Var);
    }

    @Override
    public final int b() {
        ne7 ne7Var = this.c;
        int K = ne7Var.K();
        ne7Var.Q0 = K;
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
    public final void t(vo9 vo9Var, int i) {
        if (i > 0) {
            this.c.t(vo9Var, i - 1);
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            wb wbVar = new wb((byte) 23, viewGroup.getContext(), this);
            this.e = wbVar;
            return new vo9(wbVar);
        }
        return this.c.x(viewGroup, i);
    }
}
