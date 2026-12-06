package defpackage;

import java.util.ArrayList;
public abstract class rta extends ne9 {
    public boolean m;
    public boolean n;

    public rta() {
        this.a = null;
        this.b = new ArrayList();
        this.c = (short) 120;
        this.d = (short) 120;
        this.e = (short) 250;
        this.f = (short) 250;
        this.g = (short) 250;
        this.l = (short) 0;
        this.m = true;
    }

    @Override
    public boolean a(ef9 ef9Var, n79 n79Var, n79 n79Var2) {
        int i;
        int i2;
        if (n79Var != null && ((i = n79Var.b) != (i2 = n79Var2.b) || n79Var.c != n79Var2.c || this.n)) {
            return r(ef9Var, n79Var, i, n79Var.c, i2, n79Var2.c);
        }
        p(ef9Var);
        return true;
    }

    public abstract void p(ef9 ef9Var);

    public abstract boolean q(ef9 ef9Var, ef9 ef9Var2, n79 n79Var, int i, int i2, int i3, int i4);

    public abstract boolean r(ef9 ef9Var, n79 n79Var, int i, int i2, int i3, int i4);

    public abstract void s(ef9 ef9Var, n79 n79Var);

    public boolean t(ef9 ef9Var) {
        if (this.m && !ef9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(ef9 ef9Var) {
        w(ef9Var);
        d(ef9Var);
    }

    public final void v(ef9 ef9Var) {
        x(ef9Var);
        d(ef9Var);
    }

    public abstract void y();

    public void w(ef9 ef9Var) {
    }

    public void x(ef9 ef9Var) {
    }
}
