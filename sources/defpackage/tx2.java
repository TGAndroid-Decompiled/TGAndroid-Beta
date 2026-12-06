package defpackage;
public final class tx2 extends sh0 {
    public final int F;
    public final long G;
    public final s41 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public tx2(l93 l93Var, r93 r93Var, or4 or4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, s41 s41Var) {
        super(l93Var, r93Var, or4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = s41Var;
    }

    @Override
    public final void a() {
        boolean z;
        boolean z2;
        a0a[] a0aVarArr;
        long j;
        fj2 fj2Var = this.y;
        fj2Var.getClass();
        if (this.I == 0) {
            long j2 = this.G;
            for (a0a a0aVar : (a0a[]) fj2Var.c) {
                if (a0aVar.I != j2) {
                    a0aVar.I = j2;
                    a0aVar.C = true;
                }
            }
            s41 s41Var = this.H;
            long j3 = this.w;
            long j4 = -9223372036854775807L;
            if (j3 == -9223372036854775807L) {
                j = -9223372036854775807L;
            } else {
                j = j3 - this.G;
            }
            long j5 = this.x;
            if (j5 != -9223372036854775807L) {
                j4 = j5 - this.G;
            }
            s41Var.b(fj2Var, j, j4);
        }
        try {
            r93 b = this.b.b(this.I);
            q9b q9bVar = this.r;
            hd3 hd3Var = new hd3(q9bVar, b.e, q9bVar.open(b));
            while (!this.J) {
                int b2 = this.H.a.b(hd3Var, s41.s);
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                u4f.p(z);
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
            or4 or4Var = this.d;
            String str = or4Var.s;
            int i = or4Var.V;
            int i2 = or4Var.W;
            if (al7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                p9c P = fj2Var.P(4);
                int i3 = i * i2;
                long j6 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    P.e(0, new r48());
                    P.a(i4 * j6, 0, 0, 0, null);
                }
            }
            this.I = hd3Var.d - this.b.e;
            wpe.a(this.r);
            this.K = !this.J;
        } catch (Throwable th) {
            wpe.a(this.r);
            throw th;
        }
    }

    @Override
    public final long b() {
        return this.s + this.F;
    }

    @Override
    public final void c() {
        this.J = true;
    }

    @Override
    public final boolean d() {
        return this.K;
    }
}
