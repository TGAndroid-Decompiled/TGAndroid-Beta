package defpackage;

import android.util.Pair;
import java.io.IOException;
public final class r77 implements l77, dv3 {
    public final t77 a;
    public final u77 b;

    public r77(u77 u77Var, t77 t77Var) {
        this.b = u77Var;
        this.a = t77Var;
    }

    @Override
    public final void J(int i, h77 h77Var) {
        Pair c = c(i, h77Var);
        if (c != null) {
            this.b.j.f(new q77(this, c, (byte) 0));
        }
    }

    @Override
    public final void O(int i, h77 h77Var, ih6 ih6Var, y07 y07Var, int i2) {
        Pair c = c(i, h77Var);
        if (c != null) {
            this.b.j.f(new xe7(this, c, ih6Var, y07Var, i2, (byte) 22));
        }
    }

    @Override
    public final void a(int i, h77 h77Var, Exception exc) {
        Pair c = c(i, h77Var);
        if (c != null) {
            this.b.j.f(new un6(this, c, exc, (byte) 20));
        }
    }

    @Override
    public final void b(int i, h77 h77Var, y07 y07Var) {
        Pair c = c(i, h77Var);
        if (c != null) {
            this.b.j.f(new o77(this, c, y07Var, (byte) 1));
        }
    }

    public final Pair c(int i, h77 h77Var) {
        h77 h77Var2;
        t77 t77Var = this.a;
        h77 h77Var3 = null;
        if (h77Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 < t77Var.c.size()) {
                    if (((h77) t77Var.c.get(i2)).d == h77Var.d) {
                        Object obj = h77Var.a;
                        Object obj2 = t77Var.b;
                        int i3 = vq8.n;
                        h77Var2 = h77Var.a(Pair.create(obj2, obj));
                        break;
                    }
                    i2++;
                } else {
                    h77Var2 = null;
                    break;
                }
            }
            if (h77Var2 == null) {
                return null;
            }
            h77Var3 = h77Var2;
        }
        return Pair.create(Integer.valueOf(i + t77Var.d), h77Var3);
    }

    @Override
    public final void d(int i, h77 h77Var, y07 y07Var) {
        Pair c = c(i, h77Var);
        if (c != null) {
            this.b.j.f(new o77(this, c, y07Var, (byte) 0));
        }
    }

    @Override
    public final void n(int i, h77 h77Var, int i2) {
        Pair c = c(i, h77Var);
        if (c != null) {
            this.b.j.f(new lg4(this, c, i2, (byte) 9));
        }
    }

    @Override
    public final void s(int i, h77 h77Var, ih6 ih6Var, y07 y07Var) {
        Pair c = c(i, h77Var);
        if (c != null) {
            this.b.j.f(new p77(this, c, ih6Var, y07Var, (byte) 0));
        }
    }

    @Override
    public final void u(int i, h77 h77Var, ih6 ih6Var, y07 y07Var) {
        Pair c = c(i, h77Var);
        if (c != null) {
            this.b.j.f(new p77(this, c, ih6Var, y07Var, (byte) 1));
        }
    }

    @Override
    public final void w(int i, h77 h77Var, ih6 ih6Var, y07 y07Var, IOException iOException, boolean z) {
        Pair c = c(i, h77Var);
        if (c != null) {
            this.b.j.f(new jga(this, c, ih6Var, y07Var, iOException, z, (byte) 10));
        }
    }

    @Override
    public final void x(int i, h77 h77Var, lo7 lo7Var) {
        Pair c = c(i, h77Var);
        if (c != null) {
            this.b.j.f(new un6(this, c, lo7Var, (byte) 19));
        }
    }

    @Override
    public final void z(int i, h77 h77Var) {
        Pair c = c(i, h77Var);
        if (c != null) {
            this.b.j.f(new q77(this, c, (byte) 1));
        }
    }
}
