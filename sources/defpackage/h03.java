package defpackage;
public final class h03 extends ij0 {
    public final int I;
    public final long J;
    public final i61 K;
    public long L;
    public volatile boolean M;
    public boolean N;

    public h03(ec3 ec3Var, kc3 kc3Var, cx4 cx4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, i61 i61Var) {
        super(ec3Var, kc3Var, cx4Var, i, obj, j, j2, j3, j4, j5);
        this.I = i2;
        this.J = j6;
        this.K = i61Var;
    }

    @Override
    public final void a() {
        boolean z;
        boolean z2;
        saa[] saaVarArr;
        long j;
        sa7 sa7Var = this.y;
        sa7Var.getClass();
        if (this.L == 0) {
            long j2 = this.J;
            for (saa saaVar : (saa[]) sa7Var.c) {
                if (saaVar.I != j2) {
                    saaVar.I = j2;
                    saaVar.C = true;
                }
            }
            i61 i61Var = this.K;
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
            i61Var.b(sa7Var, j, j4);
        }
        try {
            kc3 b = this.b.b(this.L);
            jlb jlbVar = this.r;
            pg3 pg3Var = new pg3(jlbVar, b.e, jlbVar.open(b));
            while (!this.M) {
                int b2 = this.K.a.b(pg3Var, i61.s);
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                i4h.q(z);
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
            cx4 cx4Var = this.d;
            String str = cx4Var.s;
            int i = cx4Var.V;
            int i2 = cx4Var.W;
            if (vt7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                z5e K = sa7Var.K(4);
                int i3 = i * i2;
                long j6 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    K.e(0, new te8());
                    K.a(i4 * j6, 0, 0, 0, null);
                }
            }
            this.L = pg3Var.d - this.b.e;
            lpg.a(this.r);
            this.N = !this.M;
        } catch (Throwable th) {
            lpg.a(this.r);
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
    public final void p() {
        this.M = true;
    }
}
