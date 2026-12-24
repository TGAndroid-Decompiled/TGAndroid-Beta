package defpackage;

import android.view.ViewGroup;
public final class lb8 extends to9 {
    public cf7 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.b() == 0) {
            return false;
        }
        return this.c.D(vp9Var);
    }

    @Override
    public final int b() {
        cf7 cf7Var = this.c;
        int K = cf7Var.K();
        cf7Var.Q0 = K;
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
    public final void t(vp9 vp9Var, int i) {
        if (i > 0) {
            this.c.t(vp9Var, i - 1);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            wb wbVar = new wb((byte) 23, viewGroup.getContext(), this);
            this.e = wbVar;
            return new vp9(wbVar);
        }
        return this.c.x(viewGroup, i);
    }
}
