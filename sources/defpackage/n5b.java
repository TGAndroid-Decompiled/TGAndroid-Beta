package defpackage;

import java.util.ArrayList;
public abstract class n5b extends ep9 {
    public boolean m;
    public boolean n;

    public n5b() {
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
    public boolean a(vp9 vp9Var, gi9 gi9Var, gi9 gi9Var2) {
        int i;
        int i2;
        if (gi9Var != null && ((i = gi9Var.b) != (i2 = gi9Var2.b) || gi9Var.c != gi9Var2.c || this.n)) {
            return r(vp9Var, gi9Var, i, gi9Var.c, i2, gi9Var2.c);
        }
        p(vp9Var);
        return true;
    }

    public abstract void p(vp9 vp9Var);

    public abstract boolean q(vp9 vp9Var, vp9 vp9Var2, gi9 gi9Var, int i, int i2, int i3, int i4);

    public abstract boolean r(vp9 vp9Var, gi9 gi9Var, int i, int i2, int i3, int i4);

    public abstract void s(vp9 vp9Var, gi9 gi9Var);

    public boolean t(vp9 vp9Var) {
        if (this.m && !vp9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(vp9 vp9Var) {
        w(vp9Var);
        d(vp9Var);
    }

    public final void v(vp9 vp9Var) {
        x(vp9Var);
        d(vp9Var);
    }

    public abstract void y();

    public void w(vp9 vp9Var) {
    }

    public void x(vp9 vp9Var) {
    }
}
