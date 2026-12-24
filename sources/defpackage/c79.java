package defpackage;

import java.io.IOException;
public final class c79 implements t3a {
    public final int a;
    public final boolean b;
    public final e79 c;

    public c79(e79 e79Var, int i, boolean z) {
        this.c = e79Var;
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
        e79 e79Var = this.c;
        e79Var.M[i].C();
        b57 b57Var = e79Var.y;
        int v3 = e79Var.d.v3(e79Var.W);
        IOException iOException = (IOException) b57Var.d;
        if (iOException == null) {
            uh6 uh6Var = (uh6) b57Var.c;
            if (uh6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = uh6Var.a;
                }
                IOException iOException2 = uh6Var.e;
                if (iOException2 != null && uh6Var.f > v3) {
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
        e79 e79Var = this.c;
        if (!e79Var.D() && e79Var.M[this.a].A(e79Var.j0)) {
            return true;
        }
        return false;
    }

    @Override
    public final int o(long j) {
        e79 e79Var = this.c;
        if (e79Var.D()) {
            return 0;
        }
        int i = this.a;
        e79Var.y(i);
        r3a r3aVar = e79Var.M[i];
        int x = r3aVar.x(j, e79Var.j0);
        r3aVar.L(x);
        if (x == 0) {
            e79Var.z(i);
        }
        return x;
    }

    @Override
    public final int r(fn4 fn4Var, ic3 ic3Var, int i) {
        e79 e79Var = this.c;
        if (e79Var.D()) {
            return -3;
        }
        int i2 = this.a;
        e79Var.y(i2);
        int F = e79Var.M[i2].F(fn4Var, ic3Var, i, e79Var.j0);
        if (F == -3) {
            e79Var.z(i2);
        }
        return F;
    }
}
