package defpackage;

import java.io.IOException;
public final class py8 implements tv9 {
    public final int a;
    public final boolean b;
    public final ry8 c;

    public py8(ry8 ry8Var, int i, boolean z) {
        this.c = ry8Var;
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
        ry8 ry8Var = this.c;
        ry8Var.M[i].C();
        oz6 oz6Var = ry8Var.y;
        int v3 = ry8Var.d.v3(ry8Var.W);
        IOException iOException = (IOException) oz6Var.d;
        if (iOException == null) {
            mc6 mc6Var = (mc6) oz6Var.c;
            if (mc6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = mc6Var.a;
                }
                IOException iOException2 = mc6Var.e;
                if (iOException2 != null && mc6Var.f > v3) {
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
        ry8 ry8Var = this.c;
        if (!ry8Var.C() && ry8Var.M[this.a].A(ry8Var.j0)) {
            return true;
        }
        return false;
    }

    @Override
    public final int m(long j) {
        ry8 ry8Var = this.c;
        if (ry8Var.C()) {
            return 0;
        }
        int i = this.a;
        ry8Var.v(i);
        rv9 rv9Var = ry8Var.M[i];
        int x = rv9Var.x(j, ry8Var.j0);
        rv9Var.L(x);
        if (x == 0) {
            ry8Var.x(i);
        }
        return x;
    }

    @Override
    public final int p(pk4 pk4Var, ab3 ab3Var, int i) {
        ry8 ry8Var = this.c;
        if (ry8Var.C()) {
            return -3;
        }
        int i2 = this.a;
        ry8Var.v(i2);
        int F = ry8Var.M[i2].F(pk4Var, ab3Var, i, ry8Var.j0);
        if (F == -3) {
            ry8Var.x(i2);
        }
        return F;
    }
}
