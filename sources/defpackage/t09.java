package defpackage;

import java.io.IOException;
public final class t09 implements ux9 {
    public final int a;
    public final boolean b;
    public final v09 c;

    public t09(v09 v09Var, int i, boolean z) {
        this.c = v09Var;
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
        v09 v09Var = this.c;
        v09Var.M[i].C();
        u07 u07Var = v09Var.y;
        int v3 = v09Var.d.v3(v09Var.W);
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
        v09 v09Var = this.c;
        if (!v09Var.C() && v09Var.M[this.a].A(v09Var.j0)) {
            return true;
        }
        return false;
    }

    @Override
    public final int m(long j) {
        v09 v09Var = this.c;
        if (v09Var.C()) {
            return 0;
        }
        int i = this.a;
        v09Var.v(i);
        sx9 sx9Var = v09Var.M[i];
        int x = sx9Var.x(j, v09Var.j0);
        sx9Var.L(x);
        if (x == 0) {
            v09Var.x(i);
        }
        return x;
    }

    @Override
    public final int p(jl4 jl4Var, ya3 ya3Var, int i) {
        v09 v09Var = this.c;
        if (v09Var.C()) {
            return -3;
        }
        int i2 = this.a;
        v09Var.v(i2);
        int F = v09Var.M[i2].F(jl4Var, ya3Var, i, v09Var.j0);
        if (F == -3) {
            v09Var.x(i2);
        }
        return F;
    }
}
