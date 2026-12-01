package defpackage;

import android.view.ViewGroup;
public final class cz7 extends tb9 {
    public v47 c;
    public Integer d;
    public sb e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.b() == 0) {
            return false;
        }
        return this.c.D(zc9Var);
    }

    @Override
    public final int b() {
        v47 v47Var = this.c;
        int K = v47Var.K();
        v47Var.N0 = K;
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
    public final void t(zc9 zc9Var, int i) {
        if (i > 0) {
            this.c.t(zc9Var, i - 1);
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            sb sbVar = new sb((byte) 23, viewGroup.getContext(), this);
            this.e = sbVar;
            return new zc9(sbVar);
        }
        return this.c.x(viewGroup, i);
    }
}
