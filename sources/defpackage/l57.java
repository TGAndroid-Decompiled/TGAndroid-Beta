package defpackage;

import android.util.Pair;
import java.io.IOException;
public final class l57 implements f57, wt3 {
    public final n57 a;
    public final o57 b;

    public l57(o57 o57Var, n57 n57Var) {
        this.b = o57Var;
        this.a = n57Var;
    }

    @Override
    public final void I(int i, b57 b57Var) {
        Pair b = b(i, b57Var);
        if (b != null) {
            this.b.j.e(new k57(this, b, (byte) 0));
        }
    }

    @Override
    public final void N(int i, b57 b57Var, pl2 pl2Var) {
        Pair b = b(i, b57Var);
        if (b != null) {
            this.b.j.e(new vm6(this, b, pl2Var, (byte) 14));
        }
    }

    @Override
    public final void O(int i, b57 b57Var, dg6 dg6Var, qy6 qy6Var, int i2) {
        Pair b = b(i, b57Var);
        if (b != null) {
            this.b.j.e(new ad7(this, b, dg6Var, qy6Var, i2, (byte) 22));
        }
    }

    @Override
    public final void a(int i, b57 b57Var, Exception exc) {
        Pair b = b(i, b57Var);
        if (b != null) {
            this.b.j.e(new vm6(this, b, exc, (byte) 15));
        }
    }

    public final Pair b(int i, b57 b57Var) {
        b57 b57Var2;
        n57 n57Var = this.a;
        b57 b57Var3 = null;
        if (b57Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 < n57Var.c.size()) {
                    if (((b57) n57Var.c.get(i2)).d == b57Var.d) {
                        Object obj = b57Var.a;
                        Object obj2 = n57Var.b;
                        int i3 = io8.n;
                        b57Var2 = b57Var.a(Pair.create(obj2, obj));
                        break;
                    }
                    i2++;
                } else {
                    b57Var2 = null;
                    break;
                }
            }
            if (b57Var2 == null) {
                return null;
            }
            b57Var3 = b57Var2;
        }
        return Pair.create(Integer.valueOf(i + n57Var.d), b57Var3);
    }

    @Override
    public final void j(int i, b57 b57Var, qy6 qy6Var) {
        Pair b = b(i, b57Var);
        if (b != null) {
            this.b.j.e(new i57(this, b, qy6Var, (byte) 1));
        }
    }

    @Override
    public final void k(int i, b57 b57Var, qy6 qy6Var) {
        Pair b = b(i, b57Var);
        if (b != null) {
            this.b.j.e(new i57(this, b, qy6Var, (byte) 0));
        }
    }

    @Override
    public final void n(int i, b57 b57Var, int i2) {
        Pair b = b(i, b57Var);
        if (b != null) {
            this.b.j.e(new bf4(this, b, i2, (byte) 9));
        }
    }

    @Override
    public final void s(int i, b57 b57Var, dg6 dg6Var, qy6 qy6Var) {
        Pair b = b(i, b57Var);
        if (b != null) {
            this.b.j.e(new j57(this, b, dg6Var, qy6Var, (byte) 0));
        }
    }

    @Override
    public final void u(int i, b57 b57Var, dg6 dg6Var, qy6 qy6Var) {
        Pair b = b(i, b57Var);
        if (b != null) {
            this.b.j.e(new j57(this, b, dg6Var, qy6Var, (byte) 1));
        }
    }

    @Override
    public final void w(int i, b57 b57Var, dg6 dg6Var, qy6 qy6Var, IOException iOException, boolean z) {
        Pair b = b(i, b57Var);
        if (b != null) {
            this.b.j.e(new pea(this, b, dg6Var, qy6Var, iOException, z, (byte) 10));
        }
    }

    @Override
    public final void y(int i, b57 b57Var) {
        Pair b = b(i, b57Var);
        if (b != null) {
            this.b.j.e(new k57(this, b, (byte) 1));
        }
    }
}
