package defpackage;

import java.io.IOException;
public final class sc9 implements caa {
    public final int a;
    public final boolean b;
    public final uc9 c;

    public sc9(uc9 uc9Var, int i, boolean z) {
        this.c = uc9Var;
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
        uc9 uc9Var = this.c;
        uc9Var.P[i].C();
        ma7 ma7Var = uc9Var.y;
        int g = uc9Var.d.g(uc9Var.Z);
        IOException iOException = (IOException) ma7Var.d;
        if (iOException == null) {
            sn6 sn6Var = (sn6) ma7Var.c;
            if (sn6Var != null) {
                if (g == Integer.MIN_VALUE) {
                    g = sn6Var.a;
                }
                IOException iOException2 = sn6Var.e;
                if (iOException2 != null && sn6Var.f > g) {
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
        uc9 uc9Var = this.c;
        if (!uc9Var.D() && uc9Var.P[this.a].A(uc9Var.m0)) {
            return true;
        }
        return false;
    }

    @Override
    public final int o(long j) {
        uc9 uc9Var = this.c;
        if (uc9Var.D()) {
            return 0;
        }
        int i = this.a;
        uc9Var.y(i);
        aaa aaaVar = uc9Var.P[i];
        int x = aaaVar.x(j, uc9Var.m0);
        aaaVar.L(x);
        if (x == 0) {
            uc9Var.z(i);
        }
        return x;
    }

    @Override
    public final int r(yi4 yi4Var, ze3 ze3Var, int i) {
        uc9 uc9Var = this.c;
        if (uc9Var.D()) {
            return -3;
        }
        int i2 = this.a;
        uc9Var.y(i2);
        int F = uc9Var.P[i2].F(yi4Var, ze3Var, i, uc9Var.m0);
        if (F == -3) {
            uc9Var.z(i2);
        }
        return F;
    }
}
