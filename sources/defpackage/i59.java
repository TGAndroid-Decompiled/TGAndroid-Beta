package defpackage;

import java.io.IOException;
public final class i59 implements a2a {
    public final int a;
    public final boolean b;
    public final k59 c;

    public i59(k59 k59Var, int i, boolean z) {
        this.c = k59Var;
        this.a = i;
        this.b = z;
    }

    @Override
    public final int a() {
        if (this.b) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void b() {
        int i = this.a;
        k59 k59Var = this.c;
        k59Var.M[i].C();
        y37 y37Var = k59Var.y;
        int v3 = k59Var.d.v3(k59Var.W);
        IOException iOException = (IOException) y37Var.d;
        if (iOException == null) {
            ih6 ih6Var = (ih6) y37Var.c;
            if (ih6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = ih6Var.a;
                }
                IOException iOException2 = ih6Var.e;
                if (iOException2 != null && ih6Var.f > v3) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final boolean j() {
        k59 k59Var = this.c;
        if (!k59Var.F() && k59Var.M[this.a].A(k59Var.j0)) {
            return true;
        }
        return false;
    }

    @Override
    public final int o(long j) {
        k59 k59Var = this.c;
        if (k59Var.F()) {
            return 0;
        }
        int i = this.a;
        k59Var.y(i);
        y1a y1aVar = k59Var.M[i];
        int x = y1aVar.x(j, k59Var.j0);
        y1aVar.L(x);
        if (x == 0) {
            k59Var.A(i);
        }
        return x;
    }

    @Override
    public final int t(rq4 rq4Var, nc3 nc3Var, int i) {
        k59 k59Var = this.c;
        if (k59Var.F()) {
            return -3;
        }
        int i2 = this.a;
        k59Var.y(i2);
        int F = k59Var.M[i2].F(rq4Var, nc3Var, i, k59Var.j0);
        if (F == -3) {
            k59Var.A(i2);
        }
        return F;
    }
}
