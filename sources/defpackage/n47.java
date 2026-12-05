package defpackage;

import android.util.Pair;
import java.io.IOException;
public final class n47 implements h47, qt3 {
    public final p47 a;
    public final q47 b;

    public n47(q47 q47Var, p47 p47Var) {
        this.b = q47Var;
        this.a = p47Var;
    }

    @Override
    public final void I(int i, d47 d47Var) {
        Pair b = b(i, d47Var);
        if (b != null) {
            this.b.j.e(new m47(this, b, (byte) 0));
        }
    }

    @Override
    public final void N(int i, d47 d47Var, gl2 gl2Var) {
        Pair b = b(i, d47Var);
        if (b != null) {
            this.b.j.e(new ll6(this, b, gl2Var, (byte) 13));
        }
    }

    @Override
    public final void O(int i, d47 d47Var, ue6 ue6Var, rx6 rx6Var, int i2) {
        Pair b = b(i, d47Var);
        if (b != null) {
            this.b.j.e(new zb7(this, b, ue6Var, rx6Var, i2, (byte) 22));
        }
    }

    @Override
    public final void a(int i, d47 d47Var, Exception exc) {
        Pair b = b(i, d47Var);
        if (b != null) {
            this.b.j.e(new ll6(this, b, exc, (byte) 14));
        }
    }

    public final Pair b(int i, d47 d47Var) {
        d47 d47Var2;
        p47 p47Var = this.a;
        d47 d47Var3 = null;
        if (d47Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 < p47Var.c.size()) {
                    if (((d47) p47Var.c.get(i2)).d == d47Var.d) {
                        Object obj = d47Var.a;
                        Object obj2 = p47Var.b;
                        int i3 = en8.n;
                        d47Var2 = d47Var.a(Pair.create(obj2, obj));
                        break;
                    }
                    i2++;
                } else {
                    d47Var2 = null;
                    break;
                }
            }
            if (d47Var2 == null) {
                return null;
            }
            d47Var3 = d47Var2;
        }
        return Pair.create(Integer.valueOf(i + p47Var.d), d47Var3);
    }

    @Override
    public final void j(int i, d47 d47Var, rx6 rx6Var) {
        Pair b = b(i, d47Var);
        if (b != null) {
            this.b.j.e(new k47(this, b, rx6Var, (byte) 1));
        }
    }

    @Override
    public final void k(int i, d47 d47Var, rx6 rx6Var) {
        Pair b = b(i, d47Var);
        if (b != null) {
            this.b.j.e(new k47(this, b, rx6Var, (byte) 0));
        }
    }

    @Override
    public final void n(int i, d47 d47Var, int i2) {
        Pair b = b(i, d47Var);
        if (b != null) {
            this.b.j.e(new ue4(this, b, i2, (byte) 9));
        }
    }

    @Override
    public final void s(int i, d47 d47Var, ue6 ue6Var, rx6 rx6Var) {
        Pair b = b(i, d47Var);
        if (b != null) {
            this.b.j.e(new l47(this, b, ue6Var, rx6Var, (byte) 0));
        }
    }

    @Override
    public final void u(int i, d47 d47Var, ue6 ue6Var, rx6 rx6Var) {
        Pair b = b(i, d47Var);
        if (b != null) {
            this.b.j.e(new l47(this, b, ue6Var, rx6Var, (byte) 1));
        }
    }

    @Override
    public final void w(int i, d47 d47Var, ue6 ue6Var, rx6 rx6Var, IOException iOException, boolean z) {
        Pair b = b(i, d47Var);
        if (b != null) {
            this.b.j.e(new rda(this, b, ue6Var, rx6Var, iOException, z, (byte) 10));
        }
    }

    @Override
    public final void y(int i, d47 d47Var) {
        Pair b = b(i, d47Var);
        if (b != null) {
            this.b.j.e(new m47(this, b, (byte) 1));
        }
    }
}
