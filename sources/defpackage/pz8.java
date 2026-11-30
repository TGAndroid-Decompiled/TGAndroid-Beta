package defpackage;

import java.io.IOException;
public final class pz8 implements rw9 {
    public final int a;
    public final boolean b;
    public final rz8 c;

    public pz8(rz8 rz8Var, int i, boolean z) {
        this.c = rz8Var;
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
        rz8 rz8Var = this.c;
        rz8Var.M[i].C();
        wz6 wz6Var = rz8Var.y;
        int v3 = rz8Var.d.v3(rz8Var.W);
        IOException iOException = (IOException) wz6Var.d;
        if (iOException == null) {
            vc6 vc6Var = (vc6) wz6Var.c;
            if (vc6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = vc6Var.a;
                }
                IOException iOException2 = vc6Var.e;
                if (iOException2 != null && vc6Var.f > v3) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final int h(ao4 ao4Var, ea3 ea3Var, int i) {
        rz8 rz8Var = this.c;
        if (rz8Var.B()) {
            return -3;
        }
        int i2 = this.a;
        rz8Var.v(i2);
        int F = rz8Var.M[i2].F(ao4Var, ea3Var, i, rz8Var.j0);
        if (F == -3) {
            rz8Var.x(i2);
        }
        return F;
    }

    @Override
    public final boolean j() {
        rz8 rz8Var = this.c;
        if (!rz8Var.B() && rz8Var.M[this.a].A(rz8Var.j0)) {
            return true;
        }
        return false;
    }

    @Override
    public final int n(long j) {
        rz8 rz8Var = this.c;
        if (rz8Var.B()) {
            return 0;
        }
        int i = this.a;
        rz8Var.v(i);
        pw9 pw9Var = rz8Var.M[i];
        int x = pw9Var.x(j, rz8Var.j0);
        pw9Var.L(x);
        if (x == 0) {
            rz8Var.x(i);
        }
        return x;
    }
}
