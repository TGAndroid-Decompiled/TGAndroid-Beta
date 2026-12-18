package defpackage;

import java.io.IOException;
public final class ac9 implements o9a {
    public final int a;
    public final boolean b;
    public final cc9 c;

    public ac9(cc9 cc9Var, int i, boolean z) {
        this.c = cc9Var;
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
    public final int b(bb4 bb4Var, xd3 xd3Var, int i) {
        cc9 cc9Var = this.c;
        if (cc9Var.D()) {
            return -3;
        }
        int i2 = this.a;
        cc9Var.y(i2);
        int F = cc9Var.P[i2].F(bb4Var, xd3Var, i, cc9Var.m0);
        if (F == -3) {
            cc9Var.z(i2);
        }
        return F;
    }

    @Override
    public final void g() {
        int i = this.a;
        cc9 cc9Var = this.c;
        cc9Var.P[i].C();
        p97 p97Var = cc9Var.y;
        int f = cc9Var.d.f(cc9Var.Z);
        IOException iOException = (IOException) p97Var.d;
        if (iOException == null) {
            mm6 mm6Var = (mm6) p97Var.c;
            if (mm6Var != null) {
                if (f == Integer.MIN_VALUE) {
                    f = mm6Var.a;
                }
                IOException iOException2 = mm6Var.e;
                if (iOException2 != null && mm6Var.f > f) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final boolean k() {
        cc9 cc9Var = this.c;
        if (!cc9Var.D() && cc9Var.P[this.a].A(cc9Var.m0)) {
            return true;
        }
        return false;
    }

    @Override
    public final int p(long j) {
        cc9 cc9Var = this.c;
        if (cc9Var.D()) {
            return 0;
        }
        int i = this.a;
        cc9Var.y(i);
        m9a m9aVar = cc9Var.P[i];
        int x = m9aVar.x(j, cc9Var.m0);
        m9aVar.L(x);
        if (x == 0) {
            cc9Var.z(i);
        }
        return x;
    }
}
