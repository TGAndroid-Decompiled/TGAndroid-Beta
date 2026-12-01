package defpackage;

import android.os.Handler;
public final class rk8 implements x6c {
    public final ox9 a;
    public final jl4 b = new jl4((byte) 3, false);
    public final hj7 c = new hj7();
    public long d = -9223372036854775807L;
    public final sk8 e;

    public rk8(sk8 sk8Var, u07 u07Var) {
        this.e = sk8Var;
        this.a = new ox9(u07Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, w6c w6cVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, w6cVar);
        while (this.a.A(false)) {
            hj7 hj7Var = this.c;
            hj7Var.clear();
            if (this.a.F(this.b, hj7Var, 0, false) == -4) {
                hj7Var.c();
            } else {
                hj7Var = null;
            }
            if (hj7Var != null) {
                long j4 = hj7Var.e;
                fj7 a = this.e.c.a(hj7Var);
                if (a != null) {
                    l64 l64Var = (l64) a.a[0];
                    String str = l64Var.a;
                    String str2 = l64Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = ghc.W(ghc.r(l64Var.e));
                        } catch (m28 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            qk8 qk8Var = new qk8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, qk8Var));
                        }
                    }
                }
            }
        }
        ox9 ox9Var = this.a;
        kx9 kx9Var = ox9Var.a;
        synchronized (ox9Var) {
            int i4 = ox9Var.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = ox9Var.j(i4);
            }
        }
        kx9Var.b(j2);
    }

    @Override
    public final void b(j28 j28Var, int i, int i2) {
        this.a.b(j28Var, i, 0);
    }

    @Override
    public final int c(f83 f83Var, int i, boolean z) {
        return this.a.c(f83Var, i, z);
    }

    @Override
    public final void e(int i, j28 j28Var) {
        b(j28Var, i, 0);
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
