package defpackage;

import java.io.IOException;
public final class a49 implements o0a {
    public final int a;
    public final boolean b;
    public final c49 c;

    public a49(c49 c49Var, int i, boolean z) {
        this.c = c49Var;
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
    public final void f() {
        int i = this.a;
        c49 c49Var = this.c;
        c49Var.M[i].C();
        x27 x27Var = c49Var.y;
        int v3 = c49Var.d.v3(c49Var.W);
        IOException iOException = (IOException) x27Var.d;
        if (iOException == null) {
            hg6 hg6Var = (hg6) x27Var.c;
            if (hg6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = hg6Var.a;
                }
                IOException iOException2 = hg6Var.e;
                if (iOException2 != null && hg6Var.f > v3) {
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
        c49 c49Var = this.c;
        if (!c49Var.C() && c49Var.M[this.a].A(c49Var.j0)) {
            return true;
        }
        return false;
    }

    @Override
    public final int n(long j) {
        c49 c49Var = this.c;
        if (c49Var.C()) {
            return 0;
        }
        int i = this.a;
        c49Var.w(i);
        m0a m0aVar = c49Var.M[i];
        int x = m0aVar.x(j, c49Var.j0);
        m0aVar.L(x);
        if (x == 0) {
            c49Var.x(i);
        }
        return x;
    }

    @Override
    public final int r(bq4 bq4Var, zb3 zb3Var, int i) {
        c49 c49Var = this.c;
        if (c49Var.C()) {
            return -3;
        }
        int i2 = this.a;
        c49Var.w(i2);
        int F = c49Var.M[i2].F(bq4Var, zb3Var, i, c49Var.j0);
        if (F == -3) {
            c49Var.x(i2);
        }
        return F;
    }
}
