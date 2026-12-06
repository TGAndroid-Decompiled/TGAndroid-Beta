package defpackage;

import android.view.ViewGroup;
public final class g18 extends be9 {
    public g67 c;
    public Integer d;
    public vb e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.b() == 0) {
            return false;
        }
        return this.c.D(ef9Var);
    }

    @Override
    public final int b() {
        g67 g67Var = this.c;
        int K = g67Var.K();
        g67Var.N0 = K;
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
    public final void t(ef9 ef9Var, int i) {
        if (i > 0) {
            this.c.t(ef9Var, i - 1);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            vb vbVar = new vb((byte) 23, viewGroup.getContext(), this);
            this.e = vbVar;
            return new ef9(vbVar);
        }
        return this.c.x(viewGroup, i);
    }
}
