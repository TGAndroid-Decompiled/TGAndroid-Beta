package defpackage;

import android.util.Pair;
import java.io.IOException;
public final class k27 implements e27, as3 {
    public final m27 a;
    public final n27 b;

    public k27(n27 n27Var, m27 m27Var) {
        this.b = n27Var;
        this.a = m27Var;
    }

    @Override
    public final void I(int i, a27 a27Var) {
        Pair a = a(i, a27Var);
        if (a != null) {
            this.b.j.e(new j27(this, a, (byte) 0));
        }
    }

    @Override
    public final void N(int i, a27 a27Var, ak2 ak2Var) {
        Pair a = a(i, a27Var);
        if (a != null) {
            this.b.j.e(new ij6(this, a, ak2Var, (byte) 13));
        }
    }

    @Override
    public final void O(int i, a27 a27Var, rc6 rc6Var, pv6 pv6Var, int i2) {
        Pair a = a(i, a27Var);
        if (a != null) {
            this.b.j.e(new u97(this, a, rc6Var, pv6Var, i2, (byte) 22));
        }
    }

    public final Pair a(int i, a27 a27Var) {
        a27 a27Var2;
        m27 m27Var = this.a;
        a27 a27Var3 = null;
        if (a27Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 < m27Var.c.size()) {
                    if (((a27) m27Var.c.get(i2)).d == a27Var.d) {
                        Object obj = a27Var.a;
                        Object obj2 = m27Var.b;
                        int i3 = bk8.n;
                        a27Var2 = a27Var.a(Pair.create(obj2, obj));
                        break;
                    }
                    i2++;
                } else {
                    a27Var2 = null;
                    break;
                }
            }
            if (a27Var2 == null) {
                return null;
            }
            a27Var3 = a27Var2;
        }
        return Pair.create(Integer.valueOf(i + m27Var.d), a27Var3);
    }

    @Override
    public final void i(int i, a27 a27Var, Exception exc) {
        Pair a = a(i, a27Var);
        if (a != null) {
            this.b.j.e(new ij6(this, a, exc, (byte) 14));
        }
    }

    @Override
    public final void j(int i, a27 a27Var, pv6 pv6Var) {
        Pair a = a(i, a27Var);
        if (a != null) {
            this.b.j.e(new h27(this, a, pv6Var, (byte) 1));
        }
    }

    @Override
    public final void k(int i, a27 a27Var, pv6 pv6Var) {
        Pair a = a(i, a27Var);
        if (a != null) {
            this.b.j.e(new h27(this, a, pv6Var, (byte) 0));
        }
    }

    @Override
    public final void n(int i, a27 a27Var, int i2) {
        Pair a = a(i, a27Var);
        if (a != null) {
            this.b.j.e(new uc4(this, a, i2, (byte) 9));
        }
    }

    @Override
    public final void s(int i, a27 a27Var, rc6 rc6Var, pv6 pv6Var) {
        Pair a = a(i, a27Var);
        if (a != null) {
            this.b.j.e(new i27(this, a, rc6Var, pv6Var, (byte) 0));
        }
    }

    @Override
    public final void u(int i, a27 a27Var, rc6 rc6Var, pv6 pv6Var) {
        Pair a = a(i, a27Var);
        if (a != null) {
            this.b.j.e(new i27(this, a, rc6Var, pv6Var, (byte) 1));
        }
    }

    @Override
    public final void w(int i, a27 a27Var, rc6 rc6Var, pv6 pv6Var, IOException iOException, boolean z) {
        Pair a = a(i, a27Var);
        if (a != null) {
            this.b.j.e(new qaa(this, a, rc6Var, pv6Var, iOException, z, (byte) 10));
        }
    }

    @Override
    public final void y(int i, a27 a27Var) {
        Pair a = a(i, a27Var);
        if (a != null) {
            this.b.j.e(new j27(this, a, (byte) 1));
        }
    }
}
