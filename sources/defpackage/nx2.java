package defpackage;
public final class nx2 extends pi0 {
    public final int I;
    public final long J;
    public final f51 K;
    public long L;
    public volatile boolean M;
    public boolean N;

    public nx2(h93 h93Var, n93 n93Var, dt4 dt4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, f51 f51Var) {
        super(h93Var, n93Var, dt4Var, i, obj, j, j2, j3, j4, j5);
        this.I = i2;
        this.J = j6;
        this.K = f51Var;
    }

    @Override
    public final void a() {
        boolean z;
        boolean z2;
        d1a[] d1aVarArr;
        long j;
        v37 v37Var = this.y;
        v37Var.getClass();
        if (this.L == 0) {
            long j2 = this.J;
            for (d1a d1aVar : (d1a[]) v37Var.c) {
                if (d1aVar.I != j2) {
                    d1aVar.I = j2;
                    d1aVar.C = true;
                }
            }
            f51 f51Var = this.K;
            long j3 = this.w;
            long j4 = -9223372036854775807L;
            if (j3 == -9223372036854775807L) {
                j = -9223372036854775807L;
            } else {
                j = j3 - this.J;
            }
            long j5 = this.x;
            if (j5 != -9223372036854775807L) {
                j4 = j5 - this.J;
            }
            f51Var.b(v37Var, j, j4);
        }
        try {
            n93 b = this.b.b(this.L);
            cab cabVar = this.r;
            sd3 sd3Var = new sd3(cabVar, b.e, cabVar.open(b));
            while (!this.M) {
                int b2 = this.K.a.b(sd3Var, f51.s);
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                evh.q(z);
                if (b2 == 0) {
                    z2 = true;
                    continue;
                } else {
                    z2 = false;
                    continue;
                }
                if (!z2) {
                    break;
                }
            }
            dt4 dt4Var = this.d;
            String str = dt4Var.s;
            int i = dt4Var.V;
            int i2 = dt4Var.W;
            if (sm7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                axe L = v37Var.L(4);
                int i3 = i * i2;
                long j6 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    L.e(0, new z68());
                    L.a(i4 * j6, 0, 0, 0, null);
                }
            }
            this.L = sd3Var.d - this.b.e;
            ggh.a(this.r);
            this.N = !this.M;
        } catch (Throwable th) {
            ggh.a(this.r);
            throw th;
        }
    }

    @Override
    public final long b() {
        return this.s + this.I;
    }

    @Override
    public final boolean c() {
        return this.N;
    }

    @Override
    public final void e() {
        this.M = true;
    }
}
