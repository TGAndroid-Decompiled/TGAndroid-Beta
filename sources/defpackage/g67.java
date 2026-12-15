package defpackage;

import android.util.Pair;
import java.io.IOException;
public final class g67 implements a67, ku3 {
    public final i67 a;
    public final j67 b;

    public g67(j67 j67Var, i67 i67Var) {
        this.b = j67Var;
        this.a = i67Var;
    }

    @Override
    public final void I(int i, w57 w57Var) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new f67(this, b, (byte) 0));
        }
    }

    @Override
    public final void N(int i, w57 w57Var, bm2 bm2Var) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new rn6(this, b, bm2Var, (byte) 14));
        }
    }

    @Override
    public final void O(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var, int i2) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new xd7(this, b, zg6Var, lz6Var, i2, (byte) 22));
        }
    }

    @Override
    public final void a(int i, w57 w57Var, Exception exc) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new rn6(this, b, exc, (byte) 15));
        }
    }

    public final Pair b(int i, w57 w57Var) {
        w57 w57Var2;
        i67 i67Var = this.a;
        w57 w57Var3 = null;
        if (w57Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 < i67Var.c.size()) {
                    if (((w57) i67Var.c.get(i2)).d == w57Var.d) {
                        Object obj = w57Var.a;
                        Object obj2 = i67Var.b;
                        int i3 = ip8.n;
                        w57Var2 = w57Var.a(Pair.create(obj2, obj));
                        break;
                    }
                    i2++;
                } else {
                    w57Var2 = null;
                    break;
                }
            }
            if (w57Var2 == null) {
                return null;
            }
            w57Var3 = w57Var2;
        }
        return Pair.create(Integer.valueOf(i + i67Var.d), w57Var3);
    }

    @Override
    public final void i(int i, w57 w57Var, lz6 lz6Var) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new d67(this, b, lz6Var, (byte) 1));
        }
    }

    @Override
    public final void k(int i, w57 w57Var, lz6 lz6Var) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new d67(this, b, lz6Var, (byte) 0));
        }
    }

    @Override
    public final void n(int i, w57 w57Var, int i2) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new pf4(this, b, i2, (byte) 9));
        }
    }

    @Override
    public final void s(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new e67(this, b, zg6Var, lz6Var, (byte) 0));
        }
    }

    @Override
    public final void u(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new e67(this, b, zg6Var, lz6Var, (byte) 1));
        }
    }

    @Override
    public final void w(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var, IOException iOException, boolean z) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new ufa(this, b, zg6Var, lz6Var, iOException, z, (byte) 10));
        }
    }

    @Override
    public final void y(int i, w57 w57Var) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new f67(this, b, (byte) 1));
        }
    }
}
