package defpackage;

import android.util.Pair;
import java.io.IOException;
public final class p77 implements j77, ou3 {
    public final r77 a;
    public final s77 b;

    public p77(s77 s77Var, r77 r77Var) {
        this.b = s77Var;
        this.a = r77Var;
    }

    @Override
    public final void I(int i, f77 f77Var) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new o77(this, b, (byte) 0));
        }
    }

    @Override
    public final void N(int i, f77 f77Var, bm2 bm2Var) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new vn6(this, b, bm2Var, (byte) 17));
        }
    }

    @Override
    public final void O(int i, f77 f77Var, qh6 qh6Var, t07 t07Var, int i2) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new ef7(this, b, qh6Var, t07Var, i2, (byte) 22));
        }
    }

    @Override
    public final void a(int i, f77 f77Var, Exception exc) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new vn6(this, b, exc, (byte) 18));
        }
    }

    public final Pair b(int i, f77 f77Var) {
        f77 f77Var2;
        r77 r77Var = this.a;
        f77 f77Var3 = null;
        if (f77Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 < r77Var.c.size()) {
                    if (((f77) r77Var.c.get(i2)).d == f77Var.d) {
                        Object obj = f77Var.a;
                        Object obj2 = r77Var.b;
                        int i3 = er8.n;
                        f77Var2 = f77Var.a(Pair.create(obj2, obj));
                        break;
                    }
                    i2++;
                } else {
                    f77Var2 = null;
                    break;
                }
            }
            if (f77Var2 == null) {
                return null;
            }
            f77Var3 = f77Var2;
        }
        return Pair.create(Integer.valueOf(i + r77Var.d), f77Var3);
    }

    @Override
    public final void j(int i, f77 f77Var, t07 t07Var) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new m77(this, b, t07Var, (byte) 1));
        }
    }

    @Override
    public final void k(int i, f77 f77Var, t07 t07Var) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new m77(this, b, t07Var, (byte) 0));
        }
    }

    @Override
    public final void n(int i, f77 f77Var, int i2) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new pf4(this, b, i2, (byte) 9));
        }
    }

    @Override
    public final void s(int i, f77 f77Var, qh6 qh6Var, t07 t07Var) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new n77(this, b, qh6Var, t07Var, (byte) 0));
        }
    }

    @Override
    public final void u(int i, f77 f77Var, qh6 qh6Var, t07 t07Var) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new n77(this, b, qh6Var, t07Var, (byte) 1));
        }
    }

    @Override
    public final void w(int i, f77 f77Var, qh6 qh6Var, t07 t07Var, IOException iOException, boolean z) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new kha(this, b, qh6Var, t07Var, iOException, z, (byte) 10));
        }
    }

    @Override
    public final void y(int i, f77 f77Var) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new o77(this, b, (byte) 1));
        }
    }
}
