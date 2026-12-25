package defpackage;
public final class n03 extends lj0 {
    public final int I;
    public final long J;
    public final m61 K;
    public long L;
    public volatile boolean M;
    public boolean N;

    public n03(kc3 kc3Var, qc3 qc3Var, gx4 gx4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, m61 m61Var) {
        super(kc3Var, qc3Var, gx4Var, i, obj, j, j2, j3, j4, j5);
        this.I = i2;
        this.J = j6;
        this.K = m61Var;
    }

    @Override
    public final void a() {
        boolean z;
        boolean z2;
        aaa[] aaaVarArr;
        long j;
        la7 la7Var = this.y;
        la7Var.getClass();
        if (this.L == 0) {
            long j2 = this.J;
            for (aaa aaaVar : (aaa[]) la7Var.c) {
                if (aaaVar.I != j2) {
                    aaaVar.I = j2;
                    aaaVar.C = true;
                }
            }
            m61 m61Var = this.K;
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
            m61Var.b(la7Var, j, j4);
        }
        try {
            qc3 b = this.b.b(this.L);
            rkb rkbVar = this.r;
            vg3 vg3Var = new vg3(rkbVar, b.e, rkbVar.open(b));
            while (!this.M) {
                int b2 = this.K.a.b(vg3Var, m61.s);
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                tjf.q(z);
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
            gx4 gx4Var = this.d;
            String str = gx4Var.s;
            int i = gx4Var.V;
            int i2 = gx4Var.W;
            if (lt7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                llc R = la7Var.R(4);
                int i3 = i * i2;
                long j6 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    R.e(0, new yd8());
                    R.a(i4 * j6, 0, 0, 0, null);
                }
            }
            this.L = vg3Var.d - this.b.e;
            w4f.a(this.r);
            this.N = !this.M;
        } catch (Throwable th) {
            w4f.a(this.r);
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
