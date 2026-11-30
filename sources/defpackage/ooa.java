package defpackage;

import java.util.ArrayList;
public abstract class ooa extends w99 {
    public boolean m;
    public boolean n;

    public ooa() {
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
    public boolean a(na9 na9Var, u29 u29Var, u29 u29Var2) {
        int i;
        int i2;
        if (u29Var != null && ((i = u29Var.b) != (i2 = u29Var2.b) || u29Var.c != u29Var2.c || this.n)) {
            return r(na9Var, u29Var, i, u29Var.c, i2, u29Var2.c);
        }
        p(na9Var);
        return true;
    }

    public abstract void p(na9 na9Var);

    public abstract boolean q(na9 na9Var, na9 na9Var2, u29 u29Var, int i, int i2, int i3, int i4);

    public abstract boolean r(na9 na9Var, u29 u29Var, int i, int i2, int i3, int i4);

    public abstract void s(na9 na9Var, u29 u29Var);

    public boolean t(na9 na9Var) {
        if (this.m && !na9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(na9 na9Var) {
        w(na9Var);
        d(na9Var);
    }

    public final void v(na9 na9Var) {
        x(na9Var);
        d(na9Var);
    }

    public abstract void y();

    public void w(na9 na9Var) {
    }

    public void x(na9 na9Var) {
    }
}
