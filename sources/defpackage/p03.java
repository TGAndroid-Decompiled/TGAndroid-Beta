package defpackage;
public final class p03 extends lj0 {
    public final int I;
    public final long J;
    public final o61 K;
    public long L;
    public volatile boolean M;
    public boolean N;

    public p03(mc3 mc3Var, sc3 sc3Var, ix4 ix4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, o61 o61Var) {
        super(mc3Var, sc3Var, ix4Var, i, obj, j, j2, j3, j4, j5);
        this.I = i2;
        this.J = j6;
        this.K = o61Var;
    }

    @Override
    public final void a() {
        boolean z;
        boolean z2;
        aba[] abaVarArr;
        long j;
        ab7 ab7Var = this.y;
        ab7Var.getClass();
        if (this.L == 0) {
            long j2 = this.J;
            for (aba abaVar : (aba[]) ab7Var.c) {
                if (abaVar.I != j2) {
                    abaVar.I = j2;
                    abaVar.C = true;
                }
            }
            o61 o61Var = this.K;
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
            o61Var.b(ab7Var, j, j4);
        }
        try {
            sc3 b = this.b.b(this.L);
            qlb qlbVar = this.r;
            xg3 xg3Var = new xg3(qlbVar, b.e, qlbVar.open(b));
            while (!this.M) {
                int b2 = this.K.a.b(xg3Var, o61.s);
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                alf.q(z);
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
            ix4 ix4Var = this.d;
            String str = ix4Var.s;
            int i = ix4Var.V;
            int i2 = ix4Var.W;
            if (zt7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                vmc R = ab7Var.R(4);
                int i3 = i * i2;
                long j6 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    R.e(0, new ye8());
                    R.a(i4 * j6, 0, 0, 0, null);
                }
            }
            this.L = xg3Var.d - this.b.e;
            b6f.a(this.r);
            this.N = !this.M;
        } catch (Throwable th) {
            b6f.a(this.r);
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
    public final void i() {
        this.M = true;
    }
}
