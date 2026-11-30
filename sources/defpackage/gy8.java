package defpackage;

import java.io.IOException;
public final class gy8 implements jv9 {
    public final int a;
    public final boolean b;
    public final iy8 c;

    public gy8(iy8 iy8Var, int i, boolean z) {
        this.c = iy8Var;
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
        iy8 iy8Var = this.c;
        iy8Var.M[i].C();
        vy6 vy6Var = iy8Var.y;
        int v3 = iy8Var.d.v3(iy8Var.W);
        IOException iOException = (IOException) vy6Var.d;
        if (iOException == null) {
            rb6 rb6Var = (rb6) vy6Var.c;
            if (rb6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = rb6Var.a;
                }
                IOException iOException2 = rb6Var.e;
                if (iOException2 != null && rb6Var.f > v3) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final int i(vn4 vn4Var, ba3 ba3Var, int i) {
        iy8 iy8Var = this.c;
        if (iy8Var.B()) {
            return -3;
        }
        int i2 = this.a;
        iy8Var.w(i2);
        int F = iy8Var.M[i2].F(vn4Var, ba3Var, i, iy8Var.j0);
        if (F == -3) {
            iy8Var.x(i2);
        }
        return F;
    }

    @Override
    public final boolean k() {
        iy8 iy8Var = this.c;
        if (!iy8Var.B() && iy8Var.M[this.a].A(iy8Var.j0)) {
            return true;
        }
        return false;
    }

    @Override
    public final int o(long j) {
        iy8 iy8Var = this.c;
        if (iy8Var.B()) {
            return 0;
        }
        int i = this.a;
        iy8Var.w(i);
        hv9 hv9Var = iy8Var.M[i];
        int x = hv9Var.x(j, iy8Var.j0);
        hv9Var.L(x);
        if (x == 0) {
            iy8Var.x(i);
        }
        return x;
    }
}
