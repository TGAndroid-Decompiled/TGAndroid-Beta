package defpackage;

import java.io.IOException;
public final class r29 implements rz9 {
    public final int a;
    public final boolean b;
    public final t29 c;

    public r29(t29 t29Var, int i, boolean z) {
        this.c = t29Var;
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
        t29 t29Var = this.c;
        t29Var.M[i].C();
        z17 z17Var = t29Var.y;
        int v3 = t29Var.d.v3(t29Var.W);
        IOException iOException = (IOException) z17Var.d;
        if (iOException == null) {
            ye6 ye6Var = (ye6) z17Var.c;
            if (ye6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = ye6Var.a;
                }
                IOException iOException2 = ye6Var.e;
                if (iOException2 != null && ye6Var.f > v3) {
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
        t29 t29Var = this.c;
        if (!t29Var.C() && t29Var.M[this.a].A(t29Var.j0)) {
            return true;
        }
        return false;
    }

    @Override
    public final int m(long j) {
        t29 t29Var = this.c;
        if (t29Var.C()) {
            return 0;
        }
        int i = this.a;
        t29Var.w(i);
        pz9 pz9Var = t29Var.M[i];
        int x = pz9Var.x(j, t29Var.j0);
        pz9Var.L(x);
        if (x == 0) {
            t29Var.x(i);
        }
        return x;
    }

    @Override
    public final int p(nm4 nm4Var, rb3 rb3Var, int i) {
        t29 t29Var = this.c;
        if (t29Var.C()) {
            return -3;
        }
        int i2 = this.a;
        t29Var.w(i2);
        int F = t29Var.M[i2].F(nm4Var, rb3Var, i, t29Var.j0);
        if (F == -3) {
            t29Var.x(i2);
        }
        return F;
    }
}
