package defpackage;

import android.util.Pair;
import java.io.IOException;
public final class t47 implements n47, ut3 {
    public final v47 a;
    public final w47 b;

    public t47(w47 w47Var, v47 v47Var) {
        this.b = w47Var;
        this.a = v47Var;
    }

    @Override
    public final void I(int i, j47 j47Var) {
        Pair b = b(i, j47Var);
        if (b != null) {
            this.b.j.e(new s47(this, b, (byte) 0));
        }
    }

    @Override
    public final void N(int i, j47 j47Var, ll2 ll2Var) {
        Pair b = b(i, j47Var);
        if (b != null) {
            this.b.j.e(new ql6(this, b, ll2Var, (byte) 13));
        }
    }

    @Override
    public final void O(int i, j47 j47Var, ze6 ze6Var, xx6 xx6Var, int i2) {
        Pair b = b(i, j47Var);
        if (b != null) {
            this.b.j.e(new hc7(this, b, ze6Var, xx6Var, i2, (byte) 22));
        }
    }

    @Override
    public final void a(int i, j47 j47Var, Exception exc) {
        Pair b = b(i, j47Var);
        if (b != null) {
            this.b.j.e(new ql6(this, b, exc, (byte) 14));
        }
    }

    public final Pair b(int i, j47 j47Var) {
        j47 j47Var2;
        v47 v47Var = this.a;
        j47 j47Var3 = null;
        if (j47Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 < v47Var.c.size()) {
                    if (((j47) v47Var.c.get(i2)).d == j47Var.d) {
                        Object obj = j47Var.a;
                        Object obj2 = v47Var.b;
                        int i3 = ln8.n;
                        j47Var2 = j47Var.a(Pair.create(obj2, obj));
                        break;
                    }
                    i2++;
                } else {
                    j47Var2 = null;
                    break;
                }
            }
            if (j47Var2 == null) {
                return null;
            }
            j47Var3 = j47Var2;
        }
        return Pair.create(Integer.valueOf(i + v47Var.d), j47Var3);
    }

    @Override
    public final void j(int i, j47 j47Var, xx6 xx6Var) {
        Pair b = b(i, j47Var);
        if (b != null) {
            this.b.j.e(new q47(this, b, xx6Var, (byte) 1));
        }
    }

    @Override
    public final void k(int i, j47 j47Var, xx6 xx6Var) {
        Pair b = b(i, j47Var);
        if (b != null) {
            this.b.j.e(new q47(this, b, xx6Var, (byte) 0));
        }
    }

    @Override
    public final void n(int i, j47 j47Var, int i2) {
        Pair b = b(i, j47Var);
        if (b != null) {
            this.b.j.e(new ye4(this, b, i2, (byte) 9));
        }
    }

    @Override
    public final void s(int i, j47 j47Var, ze6 ze6Var, xx6 xx6Var) {
        Pair b = b(i, j47Var);
        if (b != null) {
            this.b.j.e(new r47(this, b, ze6Var, xx6Var, (byte) 0));
        }
    }

    @Override
    public final void u(int i, j47 j47Var, ze6 ze6Var, xx6 xx6Var) {
        Pair b = b(i, j47Var);
        if (b != null) {
            this.b.j.e(new r47(this, b, ze6Var, xx6Var, (byte) 1));
        }
    }

    @Override
    public final void w(int i, j47 j47Var, ze6 ze6Var, xx6 xx6Var, IOException iOException, boolean z) {
        Pair b = b(i, j47Var);
        if (b != null) {
            this.b.j.e(new cea(this, b, ze6Var, xx6Var, iOException, z, (byte) 10));
        }
    }

    @Override
    public final void y(int i, j47 j47Var) {
        Pair b = b(i, j47Var);
        if (b != null) {
            this.b.j.e(new s47(this, b, (byte) 1));
        }
    }
}
