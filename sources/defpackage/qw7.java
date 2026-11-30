package defpackage;

import android.view.ViewGroup;
public final class qw7 extends k99 {
    public v27 c;
    public Integer d;
    public sb e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.b() == 0) {
            return false;
        }
        return this.c.D(na9Var);
    }

    @Override
    public final int b() {
        v27 v27Var = this.c;
        int K = v27Var.K();
        v27Var.N0 = K;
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
    public final void t(na9 na9Var, int i) {
        if (i > 0) {
            this.c.t(na9Var, i - 1);
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            sb sbVar = new sb((byte) 23, viewGroup.getContext(), this);
            this.e = sbVar;
            return new na9(sbVar);
        }
        return this.c.x(viewGroup, i);
    }
}
