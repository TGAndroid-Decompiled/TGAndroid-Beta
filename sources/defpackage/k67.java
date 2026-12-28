package defpackage;

import android.util.Pair;
import java.io.IOException;
public final class k67 implements e67, cv3 {
    public final m67 a;
    public final n67 b;

    public k67(n67 n67Var, m67 m67Var) {
        this.b = n67Var;
        this.a = m67Var;
    }

    @Override
    public final void J(int i, a67 a67Var) {
        Pair c = c(i, a67Var);
        if (c != null) {
            this.b.j.f(new j67(this, c, (byte) 0));
        }
    }

    @Override
    public final void O(int i, a67 a67Var, eh6 eh6Var, rz6 rz6Var, int i2) {
        Pair c = c(i, a67Var);
        if (c != null) {
            this.b.j.f(new qd7(this, c, eh6Var, rz6Var, i2, (byte) 22));
        }
    }

    @Override
    public final void a(int i, a67 a67Var, Exception exc) {
        Pair c = c(i, a67Var);
        if (c != null) {
            this.b.j.f(new in6(this, c, exc, (byte) 19));
        }
    }

    @Override
    public final void b(int i, a67 a67Var, rz6 rz6Var) {
        Pair c = c(i, a67Var);
        if (c != null) {
            this.b.j.f(new h67(this, c, rz6Var, (byte) 1));
        }
    }

    public final Pair c(int i, a67 a67Var) {
        a67 a67Var2;
        m67 m67Var = this.a;
        a67 a67Var3 = null;
        if (a67Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 < m67Var.c.size()) {
                    if (((a67) m67Var.c.get(i2)).d == a67Var.d) {
                        Object obj = a67Var.a;
                        Object obj2 = m67Var.b;
                        int i3 = dp8.n;
                        a67Var2 = a67Var.a(Pair.create(obj2, obj));
                        break;
                    }
                    i2++;
                } else {
                    a67Var2 = null;
                    break;
                }
            }
            if (a67Var2 == null) {
                return null;
            }
            a67Var3 = a67Var2;
        }
        return Pair.create(Integer.valueOf(i + m67Var.d), a67Var3);
    }

    @Override
    public final void d(int i, a67 a67Var, rz6 rz6Var) {
        Pair c = c(i, a67Var);
        if (c != null) {
            this.b.j.f(new h67(this, c, rz6Var, (byte) 0));
        }
    }

    @Override
    public final void n(int i, a67 a67Var, int i2) {
        Pair c = c(i, a67Var);
        if (c != null) {
            this.b.j.f(new kg4(this, c, i2, (byte) 9));
        }
    }

    @Override
    public final void s(int i, a67 a67Var, eh6 eh6Var, rz6 rz6Var) {
        Pair c = c(i, a67Var);
        if (c != null) {
            this.b.j.f(new i67(this, c, eh6Var, rz6Var, (byte) 0));
        }
    }

    @Override
    public final void u(int i, a67 a67Var, eh6 eh6Var, rz6 rz6Var) {
        Pair c = c(i, a67Var);
        if (c != null) {
            this.b.j.f(new i67(this, c, eh6Var, rz6Var, (byte) 1));
        }
    }

    @Override
    public final void w(int i, a67 a67Var, eh6 eh6Var, rz6 rz6Var, IOException iOException, boolean z) {
        Pair c = c(i, a67Var);
        if (c != null) {
            this.b.j.f(new qea(this, c, eh6Var, rz6Var, iOException, z, (byte) 10));
        }
    }

    @Override
    public final void x(int i, a67 a67Var, gn7 gn7Var) {
        Pair c = c(i, a67Var);
        if (c != null) {
            this.b.j.f(new in6(this, c, gn7Var, (byte) 18));
        }
    }

    @Override
    public final void z(int i, a67 a67Var) {
        Pair c = c(i, a67Var);
        if (c != null) {
            this.b.j.f(new j67(this, c, (byte) 1));
        }
    }
}
