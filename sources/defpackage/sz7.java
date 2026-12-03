package defpackage;

import android.view.ViewGroup;
public final class sz7 extends lc9 {
    public q57 c;
    public Integer d;
    public tb e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.b() == 0) {
            return false;
        }
        return this.c.D(pd9Var);
    }

    @Override
    public final int b() {
        q57 q57Var = this.c;
        int K = q57Var.K();
        q57Var.N0 = K;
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
    public final void t(pd9 pd9Var, int i) {
        if (i > 0) {
            this.c.t(pd9Var, i - 1);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            tb tbVar = new tb((byte) 23, viewGroup.getContext(), this);
            this.e = tbVar;
            return new pd9(tbVar);
        }
        return this.c.x(viewGroup, i);
    }
}
