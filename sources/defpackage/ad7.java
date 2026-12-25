package defpackage;

import android.util.Pair;
import java.io.IOException;
public final class ad7 implements uc7, hy3 {
    public final cd7 a;
    public final dd7 b;

    public ad7(dd7 dd7Var, cd7 cd7Var) {
        this.b = dd7Var;
        this.a = cd7Var;
    }

    @Override
    public final void J(int i, qc7 qc7Var) {
        Pair b = b(i, qc7Var);
        if (b != null) {
            this.b.j.f(new zc7(this, b, (byte) 0));
        }
    }

    @Override
    public final void O(int i, qc7 qc7Var, on6 on6Var, h67 h67Var, int i2) {
        Pair b = b(i, qc7Var);
        if (b != null) {
            this.b.j.f(new pk7(this, b, on6Var, h67Var, i2, (byte) 22));
        }
    }

    @Override
    public final void a(int i, qc7 qc7Var, Exception exc) {
        Pair b = b(i, qc7Var);
        if (b != null) {
            this.b.j.f(new vt6(this, b, exc, (byte) 19));
        }
    }

    public final Pair b(int i, qc7 qc7Var) {
        qc7 qc7Var2;
        cd7 cd7Var = this.a;
        qc7 qc7Var3 = null;
        if (qc7Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 < cd7Var.c.size()) {
                    if (((qc7) cd7Var.c.get(i2)).d == qc7Var.d) {
                        Object obj = qc7Var.a;
                        Object obj2 = cd7Var.b;
                        int i3 = sw8.n;
                        qc7Var2 = qc7Var.a(Pair.create(obj2, obj));
                        break;
                    }
                    i2++;
                } else {
                    qc7Var2 = null;
                    break;
                }
            }
            if (qc7Var2 == null) {
                return null;
            }
            qc7Var3 = qc7Var2;
        }
        return Pair.create(Integer.valueOf(i + cd7Var.d), qc7Var3);
    }

    @Override
    public final void i(int i, qc7 qc7Var, h67 h67Var) {
        Pair b = b(i, qc7Var);
        if (b != null) {
            this.b.j.f(new xc7(this, b, h67Var, (byte) 1));
        }
    }

    @Override
    public final void k(int i, qc7 qc7Var, h67 h67Var) {
        Pair b = b(i, qc7Var);
        if (b != null) {
            this.b.j.f(new xc7(this, b, h67Var, (byte) 0));
        }
    }

    @Override
    public final void m(int i, qc7 qc7Var, f6g f6gVar) {
        Pair b = b(i, qc7Var);
        if (b != null) {
            this.b.j.f(new vt6(this, b, f6gVar, (byte) 18));
        }
    }

    @Override
    public final void o(int i, qc7 qc7Var, int i2) {
        Pair b = b(i, qc7Var);
        if (b != null) {
            this.b.j.f(new hk4(this, b, i2, (byte) 9));
        }
    }

    @Override
    public final void t(int i, qc7 qc7Var, on6 on6Var, h67 h67Var) {
        Pair b = b(i, qc7Var);
        if (b != null) {
            this.b.j.f(new yc7(this, b, on6Var, h67Var, (byte) 0));
        }
    }

    @Override
    public final void v(int i, qc7 qc7Var, on6 on6Var, h67 h67Var) {
        Pair b = b(i, qc7Var);
        if (b != null) {
            this.b.j.f(new yc7(this, b, on6Var, h67Var, (byte) 1));
        }
    }

    @Override
    public final void x(int i, qc7 qc7Var, on6 on6Var, h67 h67Var, IOException iOException, boolean z) {
        Pair b = b(i, qc7Var);
        if (b != null) {
            this.b.j.f(new zna(this, b, on6Var, h67Var, iOException, z, (byte) 10));
        }
    }

    @Override
    public final void z(int i, qc7 qc7Var) {
        Pair b = b(i, qc7Var);
        if (b != null) {
            this.b.j.f(new zc7(this, b, (byte) 1));
        }
    }
}
