package defpackage;

import java.math.RoundingMode;
public final class u2d implements t2d {
    public final ga4 a;
    public final u7c b;
    public final rt9 c;
    public final cr4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public u2d(ga4 ga4Var, u7c u7cVar, rt9 rt9Var, String str, int i) {
        int i2;
        this.a = ga4Var;
        this.b = u7cVar;
        this.c = rt9Var;
        int i3 = rt9Var.a;
        int i4 = rt9Var.b;
        int i5 = (rt9Var.d * i3) / 8;
        int i6 = rt9Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            br4 br4Var = new br4();
            br4Var.r = ik7.n("audio/wav");
            br4Var.s = ik7.n(str);
            br4Var.i = i8;
            br4Var.j = i8;
            br4Var.t = max;
            br4Var.M = i3;
            int i9 = rt9Var.e;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            br4Var.N = i2;
            br4Var.O = i4;
            br4Var.P = i;
            this.d = new cr4(br4Var);
            return;
        }
        throw f38.a("Expected block size: " + i5 + "; got: " + i6, null);
    }

    @Override
    public final boolean a(bd3 bd3Var, long j) {
        int i;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i <= 0 || (i2 = this.g) >= (i3 = this.e)) {
                break;
            }
            int f = this.b.f(bd3Var, (int) Math.min(i3 - i2, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        rt9 rt9Var = this.c;
        int i4 = rt9Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = rt9Var.b;
            String str = gic.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + gic.b0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
            this.h += i5;
            this.g = i7;
        }
        if (i <= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override
    public final void c(int i, long j) {
        x2d x2dVar = new x2d(this.c, 1, i, j);
        this.a.m0(x2dVar);
        cr4 cr4Var = this.d;
        u7c u7cVar = this.b;
        u7cVar.g(cr4Var);
        u7cVar.d(x2dVar.e);
    }
}
