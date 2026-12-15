package defpackage;

import java.util.ArrayList;
public abstract class tva extends ng9 {
    public boolean m;
    public boolean n;

    public tva() {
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
    public boolean a(eh9 eh9Var, o99 o99Var, o99 o99Var2) {
        int i;
        int i2;
        if (o99Var != null && ((i = o99Var.b) != (i2 = o99Var2.b) || o99Var.c != o99Var2.c || this.n)) {
            return r(eh9Var, o99Var, i, o99Var.c, i2, o99Var2.c);
        }
        p(eh9Var);
        return true;
    }

    public abstract void p(eh9 eh9Var);

    public abstract boolean q(eh9 eh9Var, eh9 eh9Var2, o99 o99Var, int i, int i2, int i3, int i4);

    public abstract boolean r(eh9 eh9Var, o99 o99Var, int i, int i2, int i3, int i4);

    public abstract void s(eh9 eh9Var, o99 o99Var);

    public boolean t(eh9 eh9Var) {
        if (this.m && !eh9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(eh9 eh9Var) {
        w(eh9Var);
        d(eh9Var);
    }

    public final void v(eh9 eh9Var) {
        x(eh9Var);
        d(eh9Var);
    }

    public abstract void y();

    public void w(eh9 eh9Var) {
    }

    public void x(eh9 eh9Var) {
    }
}
