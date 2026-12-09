package defpackage;

import java.util.ArrayList;
public abstract class oua extends rf9 {
    public boolean m;
    public boolean n;

    public oua() {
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
    public boolean a(ig9 ig9Var, t89 t89Var, t89 t89Var2) {
        int i;
        int i2;
        if (t89Var != null && ((i = t89Var.b) != (i2 = t89Var2.b) || t89Var.c != t89Var2.c || this.n)) {
            return r(ig9Var, t89Var, i, t89Var.c, i2, t89Var2.c);
        }
        p(ig9Var);
        return true;
    }

    public abstract void p(ig9 ig9Var);

    public abstract boolean q(ig9 ig9Var, ig9 ig9Var2, t89 t89Var, int i, int i2, int i3, int i4);

    public abstract boolean r(ig9 ig9Var, t89 t89Var, int i, int i2, int i3, int i4);

    public abstract void s(ig9 ig9Var, t89 t89Var);

    public boolean t(ig9 ig9Var) {
        if (this.m && !ig9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(ig9 ig9Var) {
        w(ig9Var);
        d(ig9Var);
    }

    public final void v(ig9 ig9Var) {
        x(ig9Var);
        d(ig9Var);
    }

    public abstract void y();

    public void w(ig9 ig9Var) {
    }

    public void x(ig9 ig9Var) {
    }
}
