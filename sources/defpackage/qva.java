package defpackage;

import java.util.ArrayList;
public abstract class qva extends kg9 {
    public boolean m;
    public boolean n;

    public qva() {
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
    public boolean a(bh9 bh9Var, l99 l99Var, l99 l99Var2) {
        int i;
        int i2;
        if (l99Var != null && ((i = l99Var.b) != (i2 = l99Var2.b) || l99Var.c != l99Var2.c || this.n)) {
            return r(bh9Var, l99Var, i, l99Var.c, i2, l99Var2.c);
        }
        p(bh9Var);
        return true;
    }

    public abstract void p(bh9 bh9Var);

    public abstract boolean q(bh9 bh9Var, bh9 bh9Var2, l99 l99Var, int i, int i2, int i3, int i4);

    public abstract boolean r(bh9 bh9Var, l99 l99Var, int i, int i2, int i3, int i4);

    public abstract void s(bh9 bh9Var, l99 l99Var);

    public boolean t(bh9 bh9Var) {
        if (this.m && !bh9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(bh9 bh9Var) {
        w(bh9Var);
        d(bh9Var);
    }

    public final void v(bh9 bh9Var) {
        x(bh9Var);
        d(bh9Var);
    }

    public abstract void y();

    public void w(bh9 bh9Var) {
    }

    public void x(bh9 bh9Var) {
    }
}
