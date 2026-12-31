package defpackage;
public final class aw2 extends ji0 {
    public final int I;
    public final long J;
    public final u41 K;
    public long L;
    public volatile boolean M;
    public boolean N;

    public aw2(t73 t73Var, z73 z73Var, qq4 qq4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, u41 u41Var) {
        super(t73Var, z73Var, qq4Var, i, obj, j, j2, j3, j4, j5);
        this.I = i2;
        this.J = j6;
        this.K = u41Var;
    }

    @Override
    public final void a() {
        boolean z;
        boolean z2;
        yw9[] yw9VarArr;
        long j;
        e17 e17Var = this.y;
        e17Var.getClass();
        if (this.L == 0) {
            long j2 = this.J;
            for (yw9 yw9Var : (yw9[]) e17Var.c) {
                if (yw9Var.I != j2) {
                    yw9Var.I = j2;
                    yw9Var.C = true;
                }
            }
            u41 u41Var = this.K;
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
            u41Var.b(e17Var, j, j4);
        }
        try {
            z73 b = this.b.b(this.L);
            w4b w4bVar = this.r;
            ec3 ec3Var = new ec3(w4bVar, b.e, w4bVar.open(b));
            while (!this.M) {
                int b2 = this.K.a.b(ec3Var, u41.s);
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                a7i.q(z);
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
            qq4 qq4Var = this.d;
            String str = qq4Var.s;
            int i = qq4Var.V;
            int i2 = qq4Var.W;
            if (rj7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                m8f F = e17Var.F(4);
                int i3 = i * i2;
                long j6 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    F.e(0, new h48());
                    F.a(i4 * j6, 0, 0, 0, null);
                }
            }
            this.L = ec3Var.d - this.b.e;
            fsh.a(this.r);
            this.N = !this.M;
        } catch (Throwable th) {
            fsh.a(this.r);
            throw th;
        }
    }

    @Override
    public final void b() {
        this.M = true;
    }

    @Override
    public final long c() {
        return this.s + this.I;
    }

    @Override
    public final boolean d() {
        return this.N;
    }
}
