package defpackage;
public final class px2 extends pi0 {
    public final int I;
    public final long J;
    public final g51 K;
    public long L;
    public volatile boolean M;
    public boolean N;

    public px2(i93 i93Var, o93 o93Var, et4 et4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, g51 g51Var) {
        super(i93Var, o93Var, et4Var, i, obj, j, j2, j3, j4, j5);
        this.I = i2;
        this.J = j6;
        this.K = g51Var;
    }

    @Override
    public final void a() {
        boolean z;
        boolean z2;
        w2a[] w2aVarArr;
        long j;
        c57 c57Var = this.y;
        c57Var.getClass();
        if (this.L == 0) {
            long j2 = this.J;
            for (w2a w2aVar : (w2a[]) c57Var.c) {
                if (w2aVar.I != j2) {
                    w2aVar.I = j2;
                    w2aVar.C = true;
                }
            }
            g51 g51Var = this.K;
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
            g51Var.b(c57Var, j, j4);
        }
        try {
            o93 b = this.b.b(this.L);
            vbb vbbVar = this.r;
            td3 td3Var = new td3(vbbVar, b.e, vbbVar.open(b));
            while (!this.M) {
                int b2 = this.K.a.b(td3Var, g51.s);
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                wyh.q(z);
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
            et4 et4Var = this.d;
            String str = et4Var.s;
            int i = et4Var.V;
            int i2 = et4Var.W;
            if (xn7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                e0f L = c57Var.L(4);
                int i3 = i * i2;
                long j6 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    L.e(0, new r88());
                    L.a(i4 * j6, 0, 0, 0, null);
                }
            }
            this.L = td3Var.d - this.b.e;
            zjh.a(this.r);
            this.N = !this.M;
        } catch (Throwable th) {
            zjh.a(this.r);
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
