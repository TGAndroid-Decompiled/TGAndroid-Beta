package defpackage;

import java.util.ArrayList;
public abstract class g5b extends yo9 {
    public boolean m;
    public boolean n;

    public g5b() {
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
    public boolean a(pp9 pp9Var, ai9 ai9Var, ai9 ai9Var2) {
        int i;
        int i2;
        if (ai9Var != null && ((i = ai9Var.b) != (i2 = ai9Var2.b) || ai9Var.c != ai9Var2.c || this.n)) {
            return r(pp9Var, ai9Var, i, ai9Var.c, i2, ai9Var2.c);
        }
        p(pp9Var);
        return true;
    }

    public abstract void p(pp9 pp9Var);

    public abstract boolean q(pp9 pp9Var, pp9 pp9Var2, ai9 ai9Var, int i, int i2, int i3, int i4);

    public abstract boolean r(pp9 pp9Var, ai9 ai9Var, int i, int i2, int i3, int i4);

    public abstract void s(pp9 pp9Var, ai9 ai9Var);

    public boolean t(pp9 pp9Var) {
        if (this.m && !pp9Var.h()) {
            return false;
        }
        return true;
    }

    public final void u(pp9 pp9Var) {
        w(pp9Var);
        d(pp9Var);
    }

    public final void v(pp9 pp9Var) {
        x(pp9Var);
        d(pp9Var);
    }

    public abstract void y();

    public void w(pp9 pp9Var) {
    }

    public void x(pp9 pp9Var) {
    }
}
