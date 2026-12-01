package defpackage;

import android.util.Pair;
import java.io.IOException;
public final class j37 implements d37, vs3 {
    public final l37 a;
    public final m37 b;

    public j37(m37 m37Var, l37 l37Var) {
        this.b = m37Var;
        this.a = l37Var;
    }

    @Override
    public final void I(int i, z27 z27Var) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new i37(this, a, (byte) 0));
        }
    }

    @Override
    public final void N(int i, z27 z27Var, tk2 tk2Var) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new pk6(this, a, tk2Var, (byte) 12));
        }
    }

    @Override
    public final void O(int i, z27 z27Var, pd6 pd6Var, nw6 nw6Var, int i2) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new va7(this, a, pd6Var, nw6Var, i2, (byte) 22));
        }
    }

    public final Pair a(int i, z27 z27Var) {
        z27 z27Var2;
        l37 l37Var = this.a;
        z27 z27Var3 = null;
        if (z27Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 < l37Var.c.size()) {
                    if (((z27) l37Var.c.get(i2)).d == z27Var.d) {
                        Object obj = z27Var.a;
                        Object obj2 = l37Var.b;
                        int i3 = gl8.n;
                        z27Var2 = z27Var.a(Pair.create(obj2, obj));
                        break;
                    }
                    i2++;
                } else {
                    z27Var2 = null;
                    break;
                }
            }
            if (z27Var2 == null) {
                return null;
            }
            z27Var3 = z27Var2;
        }
        return Pair.create(Integer.valueOf(i + l37Var.d), z27Var3);
    }

    @Override
    public final void h(int i, z27 z27Var, Exception exc) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new pk6(this, a, exc, (byte) 13));
        }
    }

    @Override
    public final void j(int i, z27 z27Var, nw6 nw6Var) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new g37(this, a, nw6Var, (byte) 1));
        }
    }

    @Override
    public final void k(int i, z27 z27Var, nw6 nw6Var) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new g37(this, a, nw6Var, (byte) 0));
        }
    }

    @Override
    public final void n(int i, z27 z27Var, int i2) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new qd4(this, a, i2, (byte) 9));
        }
    }

    @Override
    public final void s(int i, z27 z27Var, pd6 pd6Var, nw6 nw6Var) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new h37(this, a, pd6Var, nw6Var, (byte) 0));
        }
    }

    @Override
    public final void u(int i, z27 z27Var, pd6 pd6Var, nw6 nw6Var) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new h37(this, a, pd6Var, nw6Var, (byte) 1));
        }
    }

    @Override
    public final void w(int i, z27 z27Var, pd6 pd6Var, nw6 nw6Var, IOException iOException, boolean z) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new tba(this, a, pd6Var, nw6Var, iOException, z, (byte) 10));
        }
    }

    @Override
    public final void y(int i, z27 z27Var) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new i37(this, a, (byte) 1));
        }
    }
}
