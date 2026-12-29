package defpackage;

import java.io.IOException;
public final class j69 implements y2a {
    public final int a;
    public final boolean b;
    public final l69 c;

    public j69(l69 l69Var, int i, boolean z) {
        this.c = l69Var;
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
    public final boolean d() {
        l69 l69Var = this.c;
        if (!l69Var.C() && l69Var.P[this.a].A(l69Var.m0)) {
            return true;
        }
        return false;
    }

    @Override
    public final void e() {
        int i = this.a;
        l69 l69Var = this.c;
        l69Var.P[i].C();
        d57 d57Var = l69Var.y;
        int f = l69Var.d.f(l69Var.Z);
        IOException iOException = (IOException) d57Var.d;
        if (iOException == null) {
            mh6 mh6Var = (mh6) d57Var.c;
            if (mh6Var != null) {
                if (f == Integer.MIN_VALUE) {
                    f = mh6Var.a;
                }
                IOException iOException2 = mh6Var.e;
                if (iOException2 != null && mh6Var.f > f) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final int o(long j) {
        l69 l69Var = this.c;
        if (l69Var.C()) {
            return 0;
        }
        int i = this.a;
        l69Var.x(i);
        w2a w2aVar = l69Var.P[i];
        int x = w2aVar.x(j, l69Var.m0);
        w2aVar.L(x);
        if (x == 0) {
            l69Var.y(i);
        }
        return x;
    }

    @Override
    public final int p(ey3 ey3Var, xb3 xb3Var, int i) {
        l69 l69Var = this.c;
        if (l69Var.C()) {
            return -3;
        }
        int i2 = this.a;
        l69Var.x(i2);
        int F = l69Var.P[i2].F(ey3Var, xb3Var, i, l69Var.m0);
        if (F == -3) {
            l69Var.y(i2);
        }
        return F;
    }
}
