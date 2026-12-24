package defpackage;
public final class ey2 extends zh0 {
    public final int F;
    public final long G;
    public final u41 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public ey2(x93 x93Var, da3 da3Var, is4 is4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, u41 u41Var) {
        super(x93Var, da3Var, is4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = u41Var;
    }

    @Override
    public final void a() {
        boolean z;
        boolean z2;
        r3a[] r3aVarArr;
        long j;
        vj2 vj2Var = this.y;
        vj2Var.getClass();
        if (this.I == 0) {
            long j2 = this.G;
            for (r3a r3aVar : (r3a[]) vj2Var.c) {
                if (r3aVar.I != j2) {
                    r3aVar.I = j2;
                    r3aVar.C = true;
                }
            }
            u41 u41Var = this.H;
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
            u41Var.b(vj2Var, j, j4);
        }
        try {
            da3 b = this.b.b(this.I);
            udb udbVar = this.r;
            sd3 sd3Var = new sd3(udbVar, b.e, udbVar.open(b));
            while (!this.J) {
                int b2 = this.H.a.b(sd3Var, u41.s);
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                uaf.p(z);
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
            is4 is4Var = this.d;
            String str = is4Var.s;
            int i = is4Var.V;
            int i2 = is4Var.W;
            if (yn7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                wec c0 = vj2Var.c0(4);
                int i3 = i * i2;
                long j6 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    c0.e(0, new m88());
                    c0.a(i4 * j6, 0, 0, 0, null);
                }
            }
            this.I = sd3Var.d - this.b.e;
            pve.a(this.r);
            this.K = !this.J;
        } catch (Throwable th) {
            pve.a(this.r);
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
