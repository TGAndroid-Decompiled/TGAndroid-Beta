package defpackage;
public final class nz2 extends li0 {
    public final int I;
    public final long J;
    public final o51 K;
    public long L;
    public volatile boolean M;
    public boolean N;

    public nz2(ib3 ib3Var, ob3 ob3Var, ew4 ew4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, o51 o51Var) {
        super(ib3Var, ob3Var, ew4Var, i, obj, j, j2, j3, j4, j5);
        this.I = i2;
        this.J = j6;
        this.K = o51Var;
    }

    @Override
    public final void a() {
        boolean z;
        boolean z2;
        m9a[] m9aVarArr;
        long j;
        yk2 yk2Var = this.y;
        yk2Var.getClass();
        if (this.L == 0) {
            long j2 = this.J;
            for (m9a m9aVar : (m9a[]) yk2Var.c) {
                if (m9aVar.I != j2) {
                    m9aVar.I = j2;
                    m9aVar.C = true;
                }
            }
            o51 o51Var = this.K;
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
            o51Var.b(yk2Var, j, j4);
        }
        try {
            ob3 b = this.b.b(this.L);
            sjb sjbVar = this.r;
            tf3 tf3Var = new tf3(sjbVar, b.e, sjbVar.open(b));
            while (!this.M) {
                int b2 = this.K.a.b(tf3Var, o51.s);
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                nif.q(z);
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
            ew4 ew4Var = this.d;
            String str = ew4Var.s;
            int i = ew4Var.V;
            int i2 = ew4Var.W;
            if (ns7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                rkc d0 = yk2Var.d0(4);
                int i3 = i * i2;
                long j6 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    d0.e(0, new jd8());
                    d0.a(i4 * j6, 0, 0, 0, null);
                }
            }
            this.L = tf3Var.d - this.b.e;
            o3f.a(this.r);
            this.N = !this.M;
        } catch (Throwable th) {
            o3f.a(this.r);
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
    public final void g() {
        this.M = true;
    }
}
