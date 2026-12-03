package defpackage;

import android.view.ViewGroup;
public final class rz7 extends kc9 {
    public o57 c;
    public Integer d;
    public tb e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.b() == 0) {
            return false;
        }
        return this.c.D(od9Var);
    }

    @Override
    public final int b() {
        o57 o57Var = this.c;
        int K = o57Var.K();
        o57Var.N0 = K;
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
    public final void t(od9 od9Var, int i) {
        if (i > 0) {
            this.c.t(od9Var, i - 1);
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            tb tbVar = new tb((byte) 23, viewGroup.getContext(), this);
            this.e = tbVar;
            return new od9(tbVar);
        }
        return this.c.x(viewGroup, i);
    }
}
