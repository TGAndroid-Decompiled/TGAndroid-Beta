package defpackage;

import java.io.IOException;
public final class g59 implements y1a {
    public final int a;
    public final boolean b;
    public final i59 c;

    public g59(i59 i59Var, int i, boolean z) {
        this.c = i59Var;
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
        i59 i59Var = this.c;
        i59Var.M[i].C();
        w37 w37Var = i59Var.y;
        int v3 = i59Var.d.v3(i59Var.W);
        IOException iOException = (IOException) w37Var.d;
        if (iOException == null) {
            gh6 gh6Var = (gh6) w37Var.c;
            if (gh6Var != null) {
                if (v3 == Integer.MIN_VALUE) {
                    v3 = gh6Var.a;
                }
                IOException iOException2 = gh6Var.e;
                if (iOException2 != null && gh6Var.f > v3) {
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
        i59 i59Var = this.c;
        if (!i59Var.F() && i59Var.M[this.a].A(i59Var.j0)) {
            return true;
        }
        return false;
    }

    @Override
    public final int o(long j) {
        i59 i59Var = this.c;
        if (i59Var.F()) {
            return 0;
        }
        int i = this.a;
        i59Var.y(i);
        w1a w1aVar = i59Var.M[i];
        int x = w1aVar.x(j, i59Var.j0);
        w1aVar.L(x);
        if (x == 0) {
            i59Var.A(i);
        }
        return x;
    }

    @Override
    public final int t(rq4 rq4Var, nc3 nc3Var, int i) {
        i59 i59Var = this.c;
        if (i59Var.F()) {
            return -3;
        }
        int i2 = this.a;
        i59Var.y(i2);
        int F = i59Var.M[i2].F(rq4Var, nc3Var, i, i59Var.j0);
        if (F == -3) {
            i59Var.A(i2);
        }
        return F;
    }
}
