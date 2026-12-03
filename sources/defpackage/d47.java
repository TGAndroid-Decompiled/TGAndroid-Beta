package defpackage;

import android.util.Pair;
import java.io.IOException;
public final class d47 implements x37, pt3 {
    public final f47 a;
    public final g47 b;

    public d47(g47 g47Var, f47 f47Var) {
        this.b = g47Var;
        this.a = f47Var;
    }

    @Override
    public final void I(int i, t37 t37Var) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new c47(this, a, (byte) 0));
        }
    }

    @Override
    public final void N(int i, t37 t37Var, hl2 hl2Var) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new kl6(this, a, hl2Var, (byte) 12));
        }
    }

    @Override
    public final void O(int i, t37 t37Var, ke6 ke6Var, hx6 hx6Var, int i2) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new ob7(this, a, ke6Var, hx6Var, i2, (byte) 22));
        }
    }

    public final Pair a(int i, t37 t37Var) {
        t37 t37Var2;
        f47 f47Var = this.a;
        t37 t37Var3 = null;
        if (t37Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 < f47Var.c.size()) {
                    if (((t37) f47Var.c.get(i2)).d == t37Var.d) {
                        Object obj = t37Var.a;
                        Object obj2 = f47Var.b;
                        int i3 = xl8.n;
                        t37Var2 = t37Var.a(Pair.create(obj2, obj));
                        break;
                    }
                    i2++;
                } else {
                    t37Var2 = null;
                    break;
                }
            }
            if (t37Var2 == null) {
                return null;
            }
            t37Var3 = t37Var2;
        }
        return Pair.create(Integer.valueOf(i + f47Var.d), t37Var3);
    }

    @Override
    public final void h(int i, t37 t37Var, Exception exc) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new kl6(this, a, exc, (byte) 13));
        }
    }

    @Override
    public final void j(int i, t37 t37Var, hx6 hx6Var) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new a47(this, a, hx6Var, (byte) 1));
        }
    }

    @Override
    public final void k(int i, t37 t37Var, hx6 hx6Var) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new a47(this, a, hx6Var, (byte) 0));
        }
    }

    @Override
    public final void n(int i, t37 t37Var, int i2) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new le4(this, a, i2, (byte) 9));
        }
    }

    @Override
    public final void s(int i, t37 t37Var, ke6 ke6Var, hx6 hx6Var) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new b47(this, a, ke6Var, hx6Var, (byte) 0));
        }
    }

    @Override
    public final void u(int i, t37 t37Var, ke6 ke6Var, hx6 hx6Var) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new b47(this, a, ke6Var, hx6Var, (byte) 1));
        }
    }

    @Override
    public final void w(int i, t37 t37Var, ke6 ke6Var, hx6 hx6Var, IOException iOException, boolean z) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new jca(this, a, ke6Var, hx6Var, iOException, z, (byte) 10));
        }
    }

    @Override
    public final void y(int i, t37 t37Var) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new c47(this, a, (byte) 1));
        }
    }
}
