package defpackage;

import java.io.IOException;
public final class c59 implements u1a {
    public final int a;
    public final boolean b;
    public final e59 c;

    public c59(e59 e59Var, int i, boolean z) {
        this.c = e59Var;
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
        e59 e59Var = this.c;
        e59Var.M[i].C();
        s37 s37Var = e59Var.y;
        int v3 = e59Var.d.v3(e59Var.W);
        IOException iOException = (IOException) s37Var.d;
        if (iOException == null) {
            dh6 dh6Var = (dh6) s37Var.c;
            if (dh6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = dh6Var.a;
                }
                IOException iOException2 = dh6Var.e;
                if (iOException2 != null && dh6Var.f > v3) {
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
        e59 e59Var = this.c;
        if (!e59Var.F() && e59Var.M[this.a].A(e59Var.j0)) {
            return true;
        }
        return false;
    }

    @Override
    public final int o(long j) {
        e59 e59Var = this.c;
        if (e59Var.F()) {
            return 0;
        }
        int i = this.a;
        e59Var.y(i);
        s1a s1aVar = e59Var.M[i];
        int x = s1aVar.x(j, e59Var.j0);
        s1aVar.L(x);
        if (x == 0) {
            e59Var.A(i);
        }
        return x;
    }

    @Override
    public final int t(oq4 oq4Var, nc3 nc3Var, int i) {
        e59 e59Var = this.c;
        if (e59Var.F()) {
            return -3;
        }
        int i2 = this.a;
        e59Var.y(i2);
        int F = e59Var.M[i2].F(oq4Var, nc3Var, i, e59Var.j0);
        if (F == -3) {
            e59Var.A(i2);
        }
        return F;
    }
}
