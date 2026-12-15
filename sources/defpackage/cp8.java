package defpackage;

import android.os.Handler;
public final class cp8 implements hcc {
    public final y1a a;
    public final rq4 b = new rq4((byte) 2);
    public final pm7 c = new pm7();
    public long d = -9223372036854775807L;
    public final dp8 e;

    public cp8(dp8 dp8Var, y37 y37Var) {
        this.e = dp8Var;
        this.a = new y1a(y37Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, gcc gccVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, gccVar);
        while (this.a.A(false)) {
            pm7 pm7Var = this.c;
            pm7Var.clear();
            if (this.a.F(this.b, pm7Var, 0, false) == -4) {
                pm7Var.e();
            } else {
                pm7Var = null;
            }
            if (pm7Var != null) {
                long j4 = pm7Var.e;
                nm7 a = this.e.c.a(pm7Var);
                if (a != null) {
                    e84 e84Var = (e84) a.a[0];
                    String str = e84Var.a;
                    String str2 = e84Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = smc.W(smc.r(e84Var.e));
                        } catch (y68 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            bp8 bp8Var = new bp8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, bp8Var));
                        }
                    }
                }
            }
        }
        y1a y1aVar = this.a;
        u1a u1aVar = y1aVar.a;
        synchronized (y1aVar) {
            int i4 = y1aVar.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = y1aVar.j(i4);
            }
        }
        u1aVar.b(j2);
    }

    @Override
    public final void b(v68 v68Var, int i, int i2) {
        this.a.b(v68Var, i, 0);
    }

    @Override
    public final int c(u93 u93Var, int i, boolean z) {
        return this.a.c(u93Var, i, z);
    }

    @Override
    public final void e(int i, v68 v68Var) {
        b(v68Var, i, 0);
    }

    @Override
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override
    public final void g(is4 is4Var) {
        this.a.g(is4Var);
    }

    @Override
    public final void d(long j) {
    }
}
