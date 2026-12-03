package defpackage;

import android.os.Handler;
public final class kl8 implements u7c {
    public final hy9 a;
    public final dm4 b = new dm4((byte) 3, false);
    public final bk7 c = new bk7();
    public long d = -9223372036854775807L;
    public final ll8 e;

    public kl8(ll8 ll8Var, n17 n17Var) {
        this.e = ll8Var;
        this.a = new hy9(n17Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, t7c t7cVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, t7cVar);
        while (this.a.A(false)) {
            bk7 bk7Var = this.c;
            bk7Var.clear();
            if (this.a.F(this.b, bk7Var, 0, false) == -4) {
                bk7Var.e();
            } else {
                bk7Var = null;
            }
            if (bk7Var != null) {
                long j4 = bk7Var.e;
                zj7 a = this.e.c.a(bk7Var);
                if (a != null) {
                    g74 g74Var = (g74) a.a[0];
                    String str = g74Var.a;
                    String str2 = g74Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = gic.W(gic.r(g74Var.e));
                        } catch (f38 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            jl8 jl8Var = new jl8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, jl8Var));
                        }
                    }
                }
            }
        }
        hy9 hy9Var = this.a;
        dy9 dy9Var = hy9Var.a;
        synchronized (hy9Var) {
            int i4 = hy9Var.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = hy9Var.j(i4);
            }
        }
        dy9Var.b(j2);
    }

    @Override
    public final void b(c38 c38Var, int i, int i2) {
        this.a.b(c38Var, i, 0);
    }

    @Override
    public final int c(y83 y83Var, int i, boolean z) {
        return this.a.c(y83Var, i, z);
    }

    @Override
    public final void e(int i, c38 c38Var) {
        b(c38Var, i, 0);
    }

    @Override
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override
    public final void g(cr4 cr4Var) {
        this.a.g(cr4Var);
    }

    @Override
    public final void d(long j) {
    }
}
