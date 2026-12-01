package defpackage;

import java.util.ArrayList;
public abstract class bra extends gc9 {
    public boolean m;
    public boolean n;

    public bra() {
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
    public boolean a(yc9 yc9Var, c59 c59Var, c59 c59Var2) {
        int i;
        int i2;
        if (c59Var != null && ((i = c59Var.b) != (i2 = c59Var2.b) || c59Var.c != c59Var2.c || this.n)) {
            return r(yc9Var, c59Var, i, c59Var.c, i2, c59Var2.c);
        }
        p(yc9Var);
        return true;
    }

    public abstract void p(yc9 yc9Var);

    public abstract boolean q(yc9 yc9Var, yc9 yc9Var2, c59 c59Var, int i, int i2, int i3, int i4);

    public abstract boolean r(yc9 yc9Var, c59 c59Var, int i, int i2, int i3, int i4);

    public abstract void s(yc9 yc9Var, c59 c59Var);

    public boolean t(yc9 yc9Var) {
        if (this.m && !yc9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(yc9 yc9Var) {
        w(yc9Var);
        d(yc9Var);
    }

    public final void v(yc9 yc9Var) {
        x(yc9Var);
        d(yc9Var);
    }

    public abstract void y();

    public void w(yc9 yc9Var) {
    }

    public void x(yc9 yc9Var) {
    }
}
