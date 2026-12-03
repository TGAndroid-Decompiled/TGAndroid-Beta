package defpackage;
public final class ox2 extends nh0 {
    public final int F;
    public final long G;
    public final m41 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public ox2(g93 g93Var, m93 m93Var, cr4 cr4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, m41 m41Var) {
        super(g93Var, m93Var, cr4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = m41Var;
    }

    @Override
    public final void a() {
        boolean z;
        boolean z2;
        hy9[] hy9VarArr;
        long j;
        aj2 aj2Var = this.y;
        aj2Var.getClass();
        if (this.I == 0) {
            long j2 = this.G;
            for (hy9 hy9Var : (hy9[]) aj2Var.c) {
                if (hy9Var.I != j2) {
                    hy9Var.I = j2;
                    hy9Var.C = true;
                }
            }
            m41 m41Var = this.H;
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
            m41Var.b(aj2Var, j, j4);
        }
        try {
            m93 b = this.b.b(this.I);
            t7b t7bVar = this.r;
            bd3 bd3Var = new bd3(t7bVar, b.e, t7bVar.open(b));
            while (!this.J) {
                int b2 = this.H.a.b(bd3Var, m41.s);
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                v2f.p(z);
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
            cr4 cr4Var = this.d;
            String str = cr4Var.s;
            int i = cr4Var.V;
            int i2 = cr4Var.W;
            if (ik7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                u7c R = aj2Var.R(4);
                int i3 = i * i2;
                long j6 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    R.e(0, new c38());
                    R.a(i4 * j6, 0, 0, 0, null);
                }
            }
            this.I = bd3Var.d - this.b.e;
            boe.a(this.r);
            this.K = !this.J;
        } catch (Throwable th) {
            boe.a(this.r);
            throw th;
        }
    }

    @Override
    public final long b() {
        return this.s + this.F;
    }

    @Override
    public final boolean c() {
        return this.K;
    }

    @Override
    public final void e() {
        this.J = true;
    }
}
