package defpackage;

import java.util.ArrayList;
public abstract class iua extends if9 {
    public boolean m;
    public boolean n;

    public iua() {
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
    public boolean a(zf9 zf9Var, k89 k89Var, k89 k89Var2) {
        int i;
        int i2;
        if (k89Var != null && ((i = k89Var.b) != (i2 = k89Var2.b) || k89Var.c != k89Var2.c || this.n)) {
            return r(zf9Var, k89Var, i, k89Var.c, i2, k89Var2.c);
        }
        p(zf9Var);
        return true;
    }

    public abstract void p(zf9 zf9Var);

    public abstract boolean q(zf9 zf9Var, zf9 zf9Var2, k89 k89Var, int i, int i2, int i3, int i4);

    public abstract boolean r(zf9 zf9Var, k89 k89Var, int i, int i2, int i3, int i4);

    public abstract void s(zf9 zf9Var, k89 k89Var);

    public boolean t(zf9 zf9Var) {
        if (this.m && !zf9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(zf9 zf9Var) {
        w(zf9Var);
        d(zf9Var);
    }

    public final void v(zf9 zf9Var) {
        x(zf9Var);
        d(zf9Var);
    }

    public abstract void y();

    public void w(zf9 zf9Var) {
    }

    public void x(zf9 zf9Var) {
    }
}
