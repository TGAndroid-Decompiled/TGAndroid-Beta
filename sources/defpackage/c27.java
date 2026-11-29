package defpackage;

import android.util.Pair;
import java.io.IOException;
public final class c27 implements w17, vs3 {
    public final e27 a;
    public final f27 b;

    public c27(f27 f27Var, e27 e27Var) {
        this.b = f27Var;
        this.a = e27Var;
    }

    @Override
    public final void I(int i, s17 s17Var) {
        Pair a = a(i, s17Var);
        if (a != null) {
            this.b.j.e(new b27(this, a, (byte) 0));
        }
    }

    @Override
    public final void N(int i, s17 s17Var, yk2 yk2Var) {
        Pair a = a(i, s17Var);
        if (a != null) {
            this.b.j.e(new aj6(this, a, yk2Var, (byte) 13));
        }
    }

    @Override
    public final void O(int i, s17 s17Var, ic6 ic6Var, hv6 hv6Var, int i2) {
        Pair a = a(i, s17Var);
        if (a != null) {
            this.b.j.e(new o97(this, a, ic6Var, hv6Var, i2, (byte) 22));
        }
    }

    public final Pair a(int i, s17 s17Var) {
        s17 s17Var2;
        e27 e27Var = this.a;
        s17 s17Var3 = null;
        if (s17Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 < e27Var.c.size()) {
                    if (((s17) e27Var.c.get(i2)).d == s17Var.d) {
                        Object obj = s17Var.a;
                        Object obj2 = e27Var.b;
                        int i3 = dj8.n;
                        s17Var2 = s17Var.a(Pair.create(obj2, obj));
                        break;
                    }
                    i2++;
                } else {
                    s17Var2 = null;
                    break;
                }
            }
            if (s17Var2 == null) {
                return null;
            }
            s17Var3 = s17Var2;
        }
        return Pair.create(Integer.valueOf(i + e27Var.d), s17Var3);
    }

    @Override
    public final void i(int i, s17 s17Var, Exception exc) {
        Pair a = a(i, s17Var);
        if (a != null) {
            this.b.j.e(new aj6(this, a, exc, (byte) 14));
        }
    }

    @Override
    public final void j(int i, s17 s17Var, hv6 hv6Var) {
        Pair a = a(i, s17Var);
        if (a != null) {
            this.b.j.e(new z17(this, a, hv6Var, (byte) 1));
        }
    }

    @Override
    public final void k(int i, s17 s17Var, hv6 hv6Var) {
        Pair a = a(i, s17Var);
        if (a != null) {
            this.b.j.e(new z17(this, a, hv6Var, (byte) 0));
        }
    }

    @Override
    public final void n(int i, s17 s17Var, int i2) {
        Pair a = a(i, s17Var);
        if (a != null) {
            this.b.j.e(new vc4(this, a, i2, (byte) 9));
        }
    }

    @Override
    public final void s(int i, s17 s17Var, ic6 ic6Var, hv6 hv6Var) {
        Pair a = a(i, s17Var);
        if (a != null) {
            this.b.j.e(new a27(this, a, ic6Var, hv6Var, (byte) 0));
        }
    }

    @Override
    public final void u(int i, s17 s17Var, ic6 ic6Var, hv6 hv6Var) {
        Pair a = a(i, s17Var);
        if (a != null) {
            this.b.j.e(new a27(this, a, ic6Var, hv6Var, (byte) 1));
        }
    }

    @Override
    public final void w(int i, s17 s17Var, ic6 ic6Var, hv6 hv6Var, IOException iOException, boolean z) {
        Pair a = a(i, s17Var);
        if (a != null) {
            this.b.j.e(new q9a(this, a, ic6Var, hv6Var, iOException, z, (byte) 10));
        }
    }

    @Override
    public final void y(int i, s17 s17Var) {
        Pair a = a(i, s17Var);
        if (a != null) {
            this.b.j.e(new b27(this, a, (byte) 1));
        }
    }
}
