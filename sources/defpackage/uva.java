package defpackage;

import java.util.ArrayList;
public abstract class uva extends og9 {
    public boolean m;
    public boolean n;

    public uva() {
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
    public boolean a(fh9 fh9Var, p99 p99Var, p99 p99Var2) {
        int i;
        int i2;
        if (p99Var != null && ((i = p99Var.b) != (i2 = p99Var2.b) || p99Var.c != p99Var2.c || this.n)) {
            return r(fh9Var, p99Var, i, p99Var.c, i2, p99Var2.c);
        }
        p(fh9Var);
        return true;
    }

    public abstract void p(fh9 fh9Var);

    public abstract boolean q(fh9 fh9Var, fh9 fh9Var2, p99 p99Var, int i, int i2, int i3, int i4);

    public abstract boolean r(fh9 fh9Var, p99 p99Var, int i, int i2, int i3, int i4);

    public abstract void s(fh9 fh9Var, p99 p99Var);

    public boolean t(fh9 fh9Var) {
        if (this.m && !fh9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(fh9 fh9Var) {
        w(fh9Var);
        d(fh9Var);
    }

    public final void v(fh9 fh9Var) {
        x(fh9Var);
        d(fh9Var);
    }

    public abstract void y();

    public void w(fh9 fh9Var) {
    }

    public void x(fh9 fh9Var) {
    }
}
