package defpackage;

import android.view.ViewGroup;
public final class ax7 extends t99 {
    public p37 c;
    public Integer d;
    public tb e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.b() == 0) {
            return false;
        }
        return this.c.D(xa9Var);
    }

    @Override
    public final int b() {
        p37 p37Var = this.c;
        int K = p37Var.K();
        p37Var.N0 = K;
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
    public final void t(xa9 xa9Var, int i) {
        if (i > 0) {
            this.c.t(xa9Var, i - 1);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            tb tbVar = new tb((byte) 22, viewGroup.getContext(), this);
            this.e = tbVar;
            return new xa9(tbVar);
        }
        return this.c.x(viewGroup, i);
    }
}
