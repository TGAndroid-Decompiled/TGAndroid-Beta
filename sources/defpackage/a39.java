package defpackage;

import java.io.IOException;
public final class a39 implements c0a {
    public final int a;
    public final boolean b;
    public final c39 c;

    public a39(c39 c39Var, int i, boolean z) {
        this.c = c39Var;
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
        c39 c39Var = this.c;
        c39Var.M[i].C();
        f27 f27Var = c39Var.y;
        int u3 = c39Var.d.u3(c39Var.W);
        IOException iOException = (IOException) f27Var.d;
        if (iOException == null) {
            df6 df6Var = (df6) f27Var.c;
            if (df6Var != null) {
                if (u3 == Integer.MIN_VALUE) {
                    u3 = df6Var.a;
                }
                IOException iOException2 = df6Var.e;
                if (iOException2 != null && df6Var.f > u3) {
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
        c39 c39Var = this.c;
        if (!c39Var.C() && c39Var.M[this.a].A(c39Var.j0)) {
            return true;
        }
        return false;
    }

    @Override
    public final int m(long j) {
        c39 c39Var = this.c;
        if (c39Var.C()) {
            return 0;
        }
        int i = this.a;
        c39Var.v(i);
        a0a a0aVar = c39Var.M[i];
        int x = a0aVar.x(j, c39Var.j0);
        a0aVar.L(x);
        if (x == 0) {
            c39Var.x(i);
        }
        return x;
    }

    @Override
    public final int q(xp4 xp4Var, wb3 wb3Var, int i) {
        c39 c39Var = this.c;
        if (c39Var.C()) {
            return -3;
        }
        int i2 = this.a;
        c39Var.v(i2);
        int F = c39Var.M[i2].F(xp4Var, wb3Var, i, c39Var.j0);
        if (F == -3) {
            c39Var.x(i2);
        }
        return F;
    }
}
