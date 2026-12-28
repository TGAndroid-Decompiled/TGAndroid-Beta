package defpackage;

import java.util.ArrayList;
public abstract class fua extends tf9 {
    public boolean m;
    public boolean n;

    public fua() {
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
    public boolean a(kg9 kg9Var, b99 b99Var, b99 b99Var2) {
        int i;
        int i2;
        if (b99Var != null && ((i = b99Var.b) != (i2 = b99Var2.b) || b99Var.c != b99Var2.c || this.n)) {
            return r(kg9Var, b99Var, i, b99Var.c, i2, b99Var2.c);
        }
        p(kg9Var);
        return true;
    }

    public abstract void p(kg9 kg9Var);

    public abstract boolean q(kg9 kg9Var, kg9 kg9Var2, b99 b99Var, int i, int i2, int i3, int i4);

    public abstract boolean r(kg9 kg9Var, b99 b99Var, int i, int i2, int i3, int i4);

    public abstract void s(kg9 kg9Var, b99 b99Var);

    public boolean t(kg9 kg9Var) {
        if (this.m && !kg9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(kg9 kg9Var) {
        w(kg9Var);
        d(kg9Var);
    }

    public final void v(kg9 kg9Var) {
        x(kg9Var);
        d(kg9Var);
    }

    public abstract void y();

    public void w(kg9 kg9Var) {
    }

    public void x(kg9 kg9Var) {
    }
}
