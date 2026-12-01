package defpackage;

import java.util.ArrayList;
public abstract class cra extends hc9 {
    public boolean m;
    public boolean n;

    public cra() {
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
    public boolean a(zc9 zc9Var, e59 e59Var, e59 e59Var2) {
        int i;
        int i2;
        if (e59Var != null && ((i = e59Var.b) != (i2 = e59Var2.b) || e59Var.c != e59Var2.c || this.n)) {
            return r(zc9Var, e59Var, i, e59Var.c, i2, e59Var2.c);
        }
        p(zc9Var);
        return true;
    }

    public abstract void p(zc9 zc9Var);

    public abstract boolean q(zc9 zc9Var, zc9 zc9Var2, e59 e59Var, int i, int i2, int i3, int i4);

    public abstract boolean r(zc9 zc9Var, e59 e59Var, int i, int i2, int i3, int i4);

    public abstract void s(zc9 zc9Var, e59 e59Var);

    public boolean t(zc9 zc9Var) {
        if (this.m && !zc9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(zc9 zc9Var) {
        w(zc9Var);
        d(zc9Var);
    }

    public final void v(zc9 zc9Var) {
        x(zc9Var);
        d(zc9Var);
    }

    public abstract void y();

    public void w(zc9 zc9Var) {
    }

    public void x(zc9 zc9Var) {
    }
}
