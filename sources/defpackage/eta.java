package defpackage;

import java.util.ArrayList;
public abstract class eta extends de9 {
    public boolean m;
    public boolean n;

    public eta() {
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
    public boolean a(ue9 ue9Var, e79 e79Var, e79 e79Var2) {
        int i;
        int i2;
        if (e79Var != null && ((i = e79Var.b) != (i2 = e79Var2.b) || e79Var.c != e79Var2.c || this.n)) {
            return r(ue9Var, e79Var, i, e79Var.c, i2, e79Var2.c);
        }
        p(ue9Var);
        return true;
    }

    public abstract void p(ue9 ue9Var);

    public abstract boolean q(ue9 ue9Var, ue9 ue9Var2, e79 e79Var, int i, int i2, int i3, int i4);

    public abstract boolean r(ue9 ue9Var, e79 e79Var, int i, int i2, int i3, int i4);

    public abstract void s(ue9 ue9Var, e79 e79Var);

    public boolean t(ue9 ue9Var) {
        if (this.m && !ue9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(ue9 ue9Var) {
        w(ue9Var);
        d(ue9Var);
    }

    public final void v(ue9 ue9Var) {
        x(ue9Var);
        d(ue9Var);
    }

    public abstract void y();

    public void w(ue9 ue9Var) {
    }

    public void x(ue9 ue9Var) {
    }
}
