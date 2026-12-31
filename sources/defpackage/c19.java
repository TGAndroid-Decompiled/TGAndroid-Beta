package defpackage;

import java.io.IOException;
public final class c19 implements ax9 {
    public final int a;
    public final boolean b;
    public final e19 c;

    public c19(e19 e19Var, int i, boolean z) {
        this.c = e19Var;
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
    public final void c() {
        int i = this.a;
        e19 e19Var = this.c;
        e19Var.P[i].C();
        f17 f17Var = e19Var.y;
        int e = e19Var.d.e(e19Var.Z);
        IOException iOException = (IOException) f17Var.d;
        if (iOException == null) {
            yd6 yd6Var = (yd6) f17Var.c;
            if (yd6Var != null) {
                if (e == Integer.MIN_VALUE) {
                    e = yd6Var.a;
                }
                IOException iOException2 = yd6Var.e;
                if (iOException2 != null && yd6Var.f > e) {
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
        e19 e19Var = this.c;
        if (!e19Var.D() && e19Var.P[this.a].A(e19Var.m0)) {
            return true;
        }
        return false;
    }

    @Override
    public final int n(long j) {
        e19 e19Var = this.c;
        if (e19Var.D()) {
            return 0;
        }
        int i = this.a;
        e19Var.x(i);
        yw9 yw9Var = e19Var.P[i];
        int x = yw9Var.x(j, e19Var.m0);
        yw9Var.L(x);
        if (x == 0) {
            e19Var.y(i);
        }
        return x;
    }

    @Override
    public final int p(oj3 oj3Var, ia3 ia3Var, int i) {
        e19 e19Var = this.c;
        if (e19Var.D()) {
            return -3;
        }
        int i2 = this.a;
        e19Var.x(i2);
        int F = e19Var.P[i2].F(oj3Var, ia3Var, i, e19Var.m0);
        if (F == -3) {
            e19Var.y(i2);
        }
        return F;
    }
}
