package defpackage;

import android.util.Pair;
import java.io.IOException;
public final class hd7 implements bd7, dy3 {
    public final jd7 a;
    public final kd7 b;

    public hd7(kd7 kd7Var, jd7 jd7Var) {
        this.b = kd7Var;
        this.a = jd7Var;
    }

    @Override
    public final void J(int i, xc7 xc7Var) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new gd7(this, b, (byte) 0));
        }
    }

    @Override
    public final void O(int i, xc7 xc7Var, kn6 kn6Var, p67 p67Var, int i2) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new tk7(this, b, kn6Var, p67Var, i2, (byte) 22));
        }
    }

    @Override
    public final void a(int i, xc7 xc7Var, Exception exc) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new rt6(this, b, exc, (byte) 19));
        }
    }

    public final Pair b(int i, xc7 xc7Var) {
        xc7 xc7Var2;
        jd7 jd7Var = this.a;
        xc7 xc7Var3 = null;
        if (xc7Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 < jd7Var.c.size()) {
                    if (((xc7) jd7Var.c.get(i2)).d == xc7Var.d) {
                        Object obj = xc7Var.a;
                        Object obj2 = jd7Var.b;
                        int i3 = nx8.n;
                        xc7Var2 = xc7Var.a(Pair.create(obj2, obj));
                        break;
                    }
                    i2++;
                } else {
                    xc7Var2 = null;
                    break;
                }
            }
            if (xc7Var2 == null) {
                return null;
            }
            xc7Var3 = xc7Var2;
        }
        return Pair.create(Integer.valueOf(i + jd7Var.d), xc7Var3);
    }

    @Override
    public final void i(int i, xc7 xc7Var, p67 p67Var) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new ed7(this, b, p67Var, (byte) 1));
        }
    }

    @Override
    public final void j(int i, xc7 xc7Var, p67 p67Var) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new ed7(this, b, p67Var, (byte) 0));
        }
    }

    @Override
    public final void m(int i, xc7 xc7Var, vqh vqhVar) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new rt6(this, b, vqhVar, (byte) 18));
        }
    }

    @Override
    public final void o(int i, xc7 xc7Var, int i2) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new ck4(this, b, i2, (byte) 9));
        }
    }

    @Override
    public final void t(int i, xc7 xc7Var, kn6 kn6Var, p67 p67Var) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new fd7(this, b, kn6Var, p67Var, (byte) 0));
        }
    }

    @Override
    public final void v(int i, xc7 xc7Var, kn6 kn6Var, p67 p67Var) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new fd7(this, b, kn6Var, p67Var, (byte) 1));
        }
    }

    @Override
    public final void x(int i, xc7 xc7Var, kn6 kn6Var, p67 p67Var, IOException iOException, boolean z) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new roa(this, b, kn6Var, p67Var, iOException, z, (byte) 10));
        }
    }

    @Override
    public final void z(int i, xc7 xc7Var) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new gd7(this, b, (byte) 1));
        }
    }
}
