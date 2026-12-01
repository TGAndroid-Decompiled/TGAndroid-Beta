package defpackage;

import android.util.Pair;
import java.io.IOException;
public final class i37 implements c37, us3 {
    public final k37 a;
    public final l37 b;

    public i37(l37 l37Var, k37 k37Var) {
        this.b = l37Var;
        this.a = k37Var;
    }

    @Override
    public final void I(int i, y27 y27Var) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new h37(this, a, (byte) 0));
        }
    }

    @Override
    public final void N(int i, y27 y27Var, tk2 tk2Var) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new ok6(this, a, tk2Var, (byte) 12));
        }
    }

    @Override
    public final void O(int i, y27 y27Var, od6 od6Var, mw6 mw6Var, int i2) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new va7(this, a, od6Var, mw6Var, i2, (byte) 22));
        }
    }

    public final Pair a(int i, y27 y27Var) {
        y27 y27Var2;
        k37 k37Var = this.a;
        y27 y27Var3 = null;
        if (y27Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 < k37Var.c.size()) {
                    if (((y27) k37Var.c.get(i2)).d == y27Var.d) {
                        Object obj = y27Var.a;
                        Object obj2 = k37Var.b;
                        int i3 = dl8.n;
                        y27Var2 = y27Var.a(Pair.create(obj2, obj));
                        break;
                    }
                    i2++;
                } else {
                    y27Var2 = null;
                    break;
                }
            }
            if (y27Var2 == null) {
                return null;
            }
            y27Var3 = y27Var2;
        }
        return Pair.create(Integer.valueOf(i + k37Var.d), y27Var3);
    }

    @Override
    public final void h(int i, y27 y27Var, Exception exc) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new ok6(this, a, exc, (byte) 13));
        }
    }

    @Override
    public final void j(int i, y27 y27Var, mw6 mw6Var) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new f37(this, a, mw6Var, (byte) 1));
        }
    }

    @Override
    public final void k(int i, y27 y27Var, mw6 mw6Var) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new f37(this, a, mw6Var, (byte) 0));
        }
    }

    @Override
    public final void n(int i, y27 y27Var, int i2) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new pd4(this, a, i2, (byte) 9));
        }
    }

    @Override
    public final void s(int i, y27 y27Var, od6 od6Var, mw6 mw6Var) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new g37(this, a, od6Var, mw6Var, (byte) 0));
        }
    }

    @Override
    public final void u(int i, y27 y27Var, od6 od6Var, mw6 mw6Var) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new g37(this, a, od6Var, mw6Var, (byte) 1));
        }
    }

    @Override
    public final void w(int i, y27 y27Var, od6 od6Var, mw6 mw6Var, IOException iOException, boolean z) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new qba(this, a, od6Var, mw6Var, iOException, z, (byte) 10));
        }
    }

    @Override
    public final void y(int i, y27 y27Var) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new h37(this, a, (byte) 1));
        }
    }
}
