package defpackage;

import android.util.Pair;
import java.io.IOException;
public final class b47 implements v37, ot3 {
    public final d47 a;
    public final e47 b;

    public b47(e47 e47Var, d47 d47Var) {
        this.b = e47Var;
        this.a = d47Var;
    }

    @Override
    public final void I(int i, r37 r37Var) {
        Pair a = a(i, r37Var);
        if (a != null) {
            this.b.j.e(new a47(this, a, (byte) 0));
        }
    }

    @Override
    public final void N(int i, r37 r37Var, gl2 gl2Var) {
        Pair a = a(i, r37Var);
        if (a != null) {
            this.b.j.e(new il6(this, a, gl2Var, (byte) 12));
        }
    }

    @Override
    public final void O(int i, r37 r37Var, ie6 ie6Var, fx6 fx6Var, int i2) {
        Pair a = a(i, r37Var);
        if (a != null) {
            this.b.j.e(new nb7(this, a, ie6Var, fx6Var, i2, (byte) 22));
        }
    }

    public final Pair a(int i, r37 r37Var) {
        r37 r37Var2;
        d47 d47Var = this.a;
        r37 r37Var3 = null;
        if (r37Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 < d47Var.c.size()) {
                    if (((r37) d47Var.c.get(i2)).d == r37Var.d) {
                        Object obj = r37Var.a;
                        Object obj2 = d47Var.b;
                        int i3 = wl8.n;
                        r37Var2 = r37Var.a(Pair.create(obj2, obj));
                        break;
                    }
                    i2++;
                } else {
                    r37Var2 = null;
                    break;
                }
            }
            if (r37Var2 == null) {
                return null;
            }
            r37Var3 = r37Var2;
        }
        return Pair.create(Integer.valueOf(i + d47Var.d), r37Var3);
    }

    @Override
    public final void h(int i, r37 r37Var, Exception exc) {
        Pair a = a(i, r37Var);
        if (a != null) {
            this.b.j.e(new il6(this, a, exc, (byte) 13));
        }
    }

    @Override
    public final void j(int i, r37 r37Var, fx6 fx6Var) {
        Pair a = a(i, r37Var);
        if (a != null) {
            this.b.j.e(new y37(this, a, fx6Var, (byte) 1));
        }
    }

    @Override
    public final void k(int i, r37 r37Var, fx6 fx6Var) {
        Pair a = a(i, r37Var);
        if (a != null) {
            this.b.j.e(new y37(this, a, fx6Var, (byte) 0));
        }
    }

    @Override
    public final void n(int i, r37 r37Var, int i2) {
        Pair a = a(i, r37Var);
        if (a != null) {
            this.b.j.e(new ke4(this, a, i2, (byte) 9));
        }
    }

    @Override
    public final void s(int i, r37 r37Var, ie6 ie6Var, fx6 fx6Var) {
        Pair a = a(i, r37Var);
        if (a != null) {
            this.b.j.e(new z37(this, a, ie6Var, fx6Var, (byte) 0));
        }
    }

    @Override
    public final void u(int i, r37 r37Var, ie6 ie6Var, fx6 fx6Var) {
        Pair a = a(i, r37Var);
        if (a != null) {
            this.b.j.e(new z37(this, a, ie6Var, fx6Var, (byte) 1));
        }
    }

    @Override
    public final void w(int i, r37 r37Var, ie6 ie6Var, fx6 fx6Var, IOException iOException, boolean z) {
        Pair a = a(i, r37Var);
        if (a != null) {
            this.b.j.e(new ica(this, a, ie6Var, fx6Var, iOException, z, (byte) 10));
        }
    }

    @Override
    public final void y(int i, r37 r37Var) {
        Pair a = a(i, r37Var);
        if (a != null) {
            this.b.j.e(new a47(this, a, (byte) 1));
        }
    }
}
