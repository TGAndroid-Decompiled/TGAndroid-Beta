package defpackage;

import java.util.ArrayList;
public abstract class ipa extends ac9 {
    public boolean m;
    public boolean n;

    public ipa() {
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
    public boolean a(rc9 rc9Var, n59 n59Var, n59 n59Var2) {
        int i;
        int i2;
        if (n59Var != null && ((i = n59Var.b) != (i2 = n59Var2.b) || n59Var.c != n59Var2.c || this.n)) {
            return r(rc9Var, n59Var, i, n59Var.c, i2, n59Var2.c);
        }
        p(rc9Var);
        return true;
    }

    public abstract void p(rc9 rc9Var);

    public abstract boolean q(rc9 rc9Var, rc9 rc9Var2, n59 n59Var, int i, int i2, int i3, int i4);

    public abstract boolean r(rc9 rc9Var, n59 n59Var, int i, int i2, int i3, int i4);

    public abstract void s(rc9 rc9Var, n59 n59Var);

    public boolean t(rc9 rc9Var) {
        if (this.m && !rc9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(rc9 rc9Var) {
        w(rc9Var);
        d(rc9Var);
    }

    public final void v(rc9 rc9Var) {
        x(rc9Var);
        d(rc9Var);
    }

    public abstract void y();

    public void w(rc9 rc9Var) {
    }

    public void x(rc9 rc9Var) {
    }
}
