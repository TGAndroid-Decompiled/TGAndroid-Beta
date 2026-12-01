package defpackage;

import java.io.IOException;
public final class p09 implements qx9 {
    public final int a;
    public final boolean b;
    public final r09 c;

    public p09(r09 r09Var, int i, boolean z) {
        this.c = r09Var;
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
    public final void g() {
        int i = this.a;
        r09 r09Var = this.c;
        r09Var.M[i].C();
        u07 u07Var = r09Var.y;
        int v3 = r09Var.d.v3(r09Var.W);
        IOException iOException = (IOException) u07Var.d;
        if (iOException == null) {
            sd6 sd6Var = (sd6) u07Var.c;
            if (sd6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = sd6Var.a;
                }
                IOException iOException2 = sd6Var.e;
                if (iOException2 != null && sd6Var.f > v3) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final boolean i() {
        r09 r09Var = this.c;
        if (!r09Var.C() && r09Var.M[this.a].A(r09Var.j0)) {
            return true;
        }
        return false;
    }

    @Override
    public final int m(long j) {
        r09 r09Var = this.c;
        if (r09Var.C()) {
            return 0;
        }
        int i = this.a;
        r09Var.v(i);
        ox9 ox9Var = r09Var.M[i];
        int x = ox9Var.x(j, r09Var.j0);
        ox9Var.L(x);
        if (x == 0) {
            r09Var.x(i);
        }
        return x;
    }

    @Override
    public final int p(jl4 jl4Var, ya3 ya3Var, int i) {
        r09 r09Var = this.c;
        if (r09Var.C()) {
            return -3;
        }
        int i2 = this.a;
        r09Var.v(i2);
        int F = r09Var.M[i2].F(jl4Var, ya3Var, i, r09Var.j0);
        if (F == -3) {
            r09Var.x(i2);
        }
        return F;
    }
}
