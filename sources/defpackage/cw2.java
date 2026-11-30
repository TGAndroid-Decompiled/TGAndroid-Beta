package defpackage;
public final class cw2 extends pg0 {
    public final int F;
    public final long G;
    public final p31 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public cw2(t73 t73Var, z73 z73Var, np4 np4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, p31 p31Var) {
        super(t73Var, z73Var, np4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = p31Var;
    }

    @Override
    public final void a() {
        boolean z;
        boolean z2;
        pw9[] pw9VarArr;
        long j;
        uh2 uh2Var = this.y;
        uh2Var.getClass();
        if (this.I == 0) {
            long j2 = this.G;
            for (pw9 pw9Var : (pw9[]) uh2Var.c) {
                if (pw9Var.I != j2) {
                    pw9Var.I = j2;
                    pw9Var.C = true;
                }
            }
            p31 p31Var = this.H;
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
            p31Var.b(uh2Var, j, j4);
        }
        try {
            z73 b = this.b.b(this.I);
            v5b v5bVar = this.r;
            ob3 ob3Var = new ob3(v5bVar, b.e, v5bVar.open(b));
            while (!this.J) {
                int b2 = this.H.a.b(ob3Var, p31.s);
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                u0f.p(z);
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
            np4 np4Var = this.d;
            String str = np4Var.s;
            int i = np4Var.V;
            int i2 = np4Var.W;
            if (oi7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                v5c X = uh2Var.X(4);
                int i3 = i * i2;
                long j6 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    X.e(0, new i18());
                    X.a(i4 * j6, 0, 0, 0, null);
                }
            }
            this.I = ob3Var.d - this.b.e;
            tle.a(this.r);
            this.K = !this.J;
        } catch (Throwable th) {
            tle.a(this.r);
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
