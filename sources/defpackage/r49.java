package defpackage;

import java.io.IOException;
public final class r49 implements f1a {
    public final int a;
    public final boolean b;
    public final t49 c;

    public r49(t49 t49Var, int i, boolean z) {
        this.c = t49Var;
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
    public final boolean d() {
        t49 t49Var = this.c;
        if (!t49Var.C() && t49Var.P[this.a].A(t49Var.m0)) {
            return true;
        }
        return false;
    }

    @Override
    public final void e() {
        int i = this.a;
        t49 t49Var = this.c;
        t49Var.P[i].C();
        w37 w37Var = t49Var.y;
        int f = t49Var.d.f(t49Var.Z);
        IOException iOException = (IOException) w37Var.d;
        if (iOException == null) {
            ih6 ih6Var = (ih6) w37Var.c;
            if (ih6Var != null) {
                if (f == Integer.MIN_VALUE) {
                    f = ih6Var.a;
                }
                IOException iOException2 = ih6Var.e;
                if (iOException2 != null && ih6Var.f > f) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final int o(long j) {
        t49 t49Var = this.c;
        if (t49Var.C()) {
            return 0;
        }
        int i = this.a;
        t49Var.x(i);
        d1a d1aVar = t49Var.P[i];
        int x = d1aVar.x(j, t49Var.m0);
        d1aVar.L(x);
        if (x == 0) {
            t49Var.y(i);
        }
        return x;
    }

    @Override
    public final int p(dy3 dy3Var, wb3 wb3Var, int i) {
        t49 t49Var = this.c;
        if (t49Var.C()) {
            return -3;
        }
        int i2 = this.a;
        t49Var.x(i2);
        int F = t49Var.P[i2].F(dy3Var, wb3Var, i, t49Var.m0);
        if (F == -3) {
            t49Var.y(i2);
        }
        return F;
    }
}
