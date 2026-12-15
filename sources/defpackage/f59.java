package defpackage;

import java.io.IOException;
public final class f59 implements x1a {
    public final int a;
    public final boolean b;
    public final h59 c;

    public f59(h59 h59Var, int i, boolean z) {
        this.c = h59Var;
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
        h59 h59Var = this.c;
        h59Var.M[i].C();
        v37 v37Var = h59Var.y;
        int v3 = h59Var.d.v3(h59Var.W);
        IOException iOException = (IOException) v37Var.d;
        if (iOException == null) {
            fh6 fh6Var = (fh6) v37Var.c;
            if (fh6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = fh6Var.a;
                }
                IOException iOException2 = fh6Var.e;
                if (iOException2 != null && fh6Var.f > v3) {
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
        h59 h59Var = this.c;
        if (!h59Var.F() && h59Var.M[this.a].A(h59Var.j0)) {
            return true;
        }
        return false;
    }

    @Override
    public final int o(long j) {
        h59 h59Var = this.c;
        if (h59Var.F()) {
            return 0;
        }
        int i = this.a;
        h59Var.y(i);
        v1a v1aVar = h59Var.M[i];
        int x = v1aVar.x(j, h59Var.j0);
        v1aVar.L(x);
        if (x == 0) {
            h59Var.A(i);
        }
        return x;
    }

    @Override
    public final int t(qq4 qq4Var, nc3 nc3Var, int i) {
        h59 h59Var = this.c;
        if (h59Var.F()) {
            return -3;
        }
        int i2 = this.a;
        h59Var.y(i2);
        int F = h59Var.M[i2].F(qq4Var, nc3Var, i, h59Var.j0);
        if (F == -3) {
            h59Var.A(i2);
        }
        return F;
    }
}
