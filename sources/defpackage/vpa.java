package defpackage;

import java.util.ArrayList;
public abstract class vpa extends cb9 {
    public boolean m;
    public boolean n;

    public vpa() {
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
    public boolean a(ub9 ub9Var, a49 a49Var, a49 a49Var2) {
        int i;
        int i2;
        if (a49Var != null && ((i = a49Var.b) != (i2 = a49Var2.b) || a49Var.c != a49Var2.c || this.n)) {
            return r(ub9Var, a49Var, i, a49Var.c, i2, a49Var2.c);
        }
        p(ub9Var);
        return true;
    }

    public abstract void p(ub9 ub9Var);

    public abstract boolean q(ub9 ub9Var, ub9 ub9Var2, a49 a49Var, int i, int i2, int i3, int i4);

    public abstract boolean r(ub9 ub9Var, a49 a49Var, int i, int i2, int i3, int i4);

    public abstract void s(ub9 ub9Var, a49 a49Var);

    public boolean t(ub9 ub9Var) {
        if (this.m && !ub9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(ub9 ub9Var) {
        w(ub9Var);
        d(ub9Var);
    }

    public final void v(ub9 ub9Var) {
        x(ub9Var);
        d(ub9Var);
    }

    public abstract void y();

    public void w(ub9 ub9Var) {
    }

    public void x(ub9 ub9Var) {
    }
}
