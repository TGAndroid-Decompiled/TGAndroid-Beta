package defpackage;

import java.util.ArrayList;
public abstract class r3b extends ln9 {
    public boolean m;
    public boolean n;

    public r3b() {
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
    public boolean a(co9 co9Var, mg9 mg9Var, mg9 mg9Var2) {
        int i;
        int i2;
        if (mg9Var != null && ((i = mg9Var.b) != (i2 = mg9Var2.b) || mg9Var.c != mg9Var2.c || this.n)) {
            return r(co9Var, mg9Var, i, mg9Var.c, i2, mg9Var2.c);
        }
        p(co9Var);
        return true;
    }

    public abstract void p(co9 co9Var);

    public abstract boolean q(co9 co9Var, co9 co9Var2, mg9 mg9Var, int i, int i2, int i3, int i4);

    public abstract boolean r(co9 co9Var, mg9 mg9Var, int i, int i2, int i3, int i4);

    public abstract void s(co9 co9Var, mg9 mg9Var);

    public boolean t(co9 co9Var) {
        if (this.m && !co9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(co9 co9Var) {
        w(co9Var);
        d(co9Var);
    }

    public final void v(co9 co9Var) {
        x(co9Var);
        d(co9Var);
    }

    public abstract void y();

    public void w(co9 co9Var) {
    }

    public void x(co9 co9Var) {
    }
}
