package defpackage;

import java.util.ArrayList;
public abstract class rra extends wc9 {
    public boolean m;
    public boolean n;

    public rra() {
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
    public boolean a(od9 od9Var, v59 v59Var, v59 v59Var2) {
        int i;
        int i2;
        if (v59Var != null && ((i = v59Var.b) != (i2 = v59Var2.b) || v59Var.c != v59Var2.c || this.n)) {
            return r(od9Var, v59Var, i, v59Var.c, i2, v59Var2.c);
        }
        p(od9Var);
        return true;
    }

    public abstract void p(od9 od9Var);

    public abstract boolean q(od9 od9Var, od9 od9Var2, v59 v59Var, int i, int i2, int i3, int i4);

    public abstract boolean r(od9 od9Var, v59 v59Var, int i, int i2, int i3, int i4);

    public abstract void s(od9 od9Var, v59 v59Var);

    public boolean t(od9 od9Var) {
        if (this.m && !od9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(od9 od9Var) {
        w(od9Var);
        d(od9Var);
    }

    public final void v(od9 od9Var) {
        x(od9Var);
        d(od9Var);
    }

    public abstract void y();

    public void w(od9 od9Var) {
    }

    public void x(od9 od9Var) {
    }
}
