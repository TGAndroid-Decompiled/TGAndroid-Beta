package defpackage;

import android.os.Handler;
public final class vk8 implements c7c {
    public final sx9 a;
    public final jl4 b = new jl4((byte) 3, false);
    public final ij7 c = new ij7();
    public long d = -9223372036854775807L;
    public final wk8 e;

    public vk8(wk8 wk8Var, u07 u07Var) {
        this.e = wk8Var;
        this.a = new sx9(u07Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, b7c b7cVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, b7cVar);
        while (this.a.A(false)) {
            ij7 ij7Var = this.c;
            ij7Var.clear();
            if (this.a.F(this.b, ij7Var, 0, false) == -4) {
                ij7Var.c();
            } else {
                ij7Var = null;
            }
            if (ij7Var != null) {
                long j4 = ij7Var.e;
                gj7 a = this.e.c.a(ij7Var);
                if (a != null) {
                    l64 l64Var = (l64) a.a[0];
                    String str = l64Var.a;
                    String str2 = l64Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = mhc.W(mhc.r(l64Var.e));
                        } catch (q28 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            uk8 uk8Var = new uk8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, uk8Var));
                        }
                    }
                }
            }
        }
        sx9 sx9Var = this.a;
        ox9 ox9Var = sx9Var.a;
        synchronized (sx9Var) {
            int i4 = sx9Var.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = sx9Var.j(i4);
            }
        }
        ox9Var.b(j2);
    }

    @Override
    public final void b(n28 n28Var, int i, int i2) {
        this.a.b(n28Var, i, 0);
    }

    @Override
    public final int c(f83 f83Var, int i, boolean z) {
        return this.a.c(f83Var, i, z);
    }

    @Override
    public final void e(int i, n28 n28Var) {
        b(n28Var, i, 0);
    }

    @Override
    public final int f(f83 f83Var, int i, boolean z) {
        return c(f83Var, i, z);
    }

    @Override
    public final void g(jq4 jq4Var) {
        this.a.g(jq4Var);
    }

    @Override
    public final void d(long j) {
    }
}
