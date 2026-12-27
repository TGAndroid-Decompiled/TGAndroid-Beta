package defpackage;

import java.io.IOException;
public final class od9 implements uaa {
    public final int a;
    public final boolean b;
    public final qd9 c;

    public od9(qd9 qd9Var, int i, boolean z) {
        this.c = qd9Var;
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
        qd9 qd9Var = this.c;
        qd9Var.P[i].C();
        ta7 ta7Var = qd9Var.y;
        int e = qd9Var.d.e(qd9Var.Z);
        IOException iOException = (IOException) ta7Var.d;
        if (iOException == null) {
            on6 on6Var = (on6) ta7Var.c;
            if (on6Var != null) {
                if (e == Integer.MIN_VALUE) {
                    e = on6Var.a;
                }
                IOException iOException2 = on6Var.e;
                if (iOException2 != null && on6Var.f > e) {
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
        qd9 qd9Var = this.c;
        if (!qd9Var.C() && qd9Var.P[this.a].A(qd9Var.m0)) {
            return true;
        }
        return false;
    }

    @Override
    public final int n(long j) {
        qd9 qd9Var = this.c;
        if (qd9Var.C()) {
            return 0;
        }
        int i = this.a;
        qd9Var.x(i);
        saa saaVar = qd9Var.P[i];
        int x = saaVar.x(j, qd9Var.m0);
        saaVar.L(x);
        if (x == 0) {
            qd9Var.y(i);
        }
        return x;
    }

    @Override
    public final int u(ti4 ti4Var, te3 te3Var, int i) {
        qd9 qd9Var = this.c;
        if (qd9Var.C()) {
            return -3;
        }
        int i2 = this.a;
        qd9Var.x(i2);
        int F = qd9Var.P[i2].F(ti4Var, te3Var, i, qd9Var.m0);
        if (F == -3) {
            qd9Var.y(i2);
        }
        return F;
    }
}
