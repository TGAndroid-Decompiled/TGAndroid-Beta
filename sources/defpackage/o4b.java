package defpackage;

import java.util.ArrayList;
public abstract class o4b extends eo9 {
    public boolean m;
    public boolean n;

    public o4b() {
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
    public boolean a(vo9 vo9Var, gh9 gh9Var, gh9 gh9Var2) {
        int i;
        int i2;
        if (gh9Var != null && ((i = gh9Var.b) != (i2 = gh9Var2.b) || gh9Var.c != gh9Var2.c || this.n)) {
            return r(vo9Var, gh9Var, i, gh9Var.c, i2, gh9Var2.c);
        }
        p(vo9Var);
        return true;
    }

    public abstract void p(vo9 vo9Var);

    public abstract boolean q(vo9 vo9Var, vo9 vo9Var2, gh9 gh9Var, int i, int i2, int i3, int i4);

    public abstract boolean r(vo9 vo9Var, gh9 gh9Var, int i, int i2, int i3, int i4);

    public abstract void s(vo9 vo9Var, gh9 gh9Var);

    public boolean t(vo9 vo9Var) {
        if (this.m && !vo9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(vo9 vo9Var) {
        w(vo9Var);
        d(vo9Var);
    }

    public final void v(vo9 vo9Var) {
        x(vo9Var);
        d(vo9Var);
    }

    public abstract void y();

    public void w(vo9 vo9Var) {
    }

    public void x(vo9 vo9Var) {
    }
}
