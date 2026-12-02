package defpackage;

import java.math.RoundingMode;
public final class v2d implements u2d {
    public final ha4 a;
    public final v7c b;
    public final st9 c;
    public final dr4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public v2d(ha4 ha4Var, v7c v7cVar, st9 st9Var, String str, int i) {
        int i2;
        this.a = ha4Var;
        this.b = v7cVar;
        this.c = st9Var;
        int i3 = st9Var.a;
        int i4 = st9Var.b;
        int i5 = (st9Var.d * i3) / 8;
        int i6 = st9Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            cr4 cr4Var = new cr4();
            cr4Var.r = jk7.n("audio/wav");
            cr4Var.s = jk7.n(str);
            cr4Var.i = i8;
            cr4Var.j = i8;
            cr4Var.t = max;
            cr4Var.M = i3;
            int i9 = st9Var.e;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            cr4Var.N = i2;
            cr4Var.O = i4;
            cr4Var.P = i;
            this.d = new dr4(cr4Var);
            return;
        }
        throw g38.a("Expected block size: " + i5 + "; got: " + i6, null);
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
        st9 st9Var = this.c;
        int i4 = st9Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = st9Var.b;
            String str = hic.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + hic.b0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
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
        y2d y2dVar = new y2d(this.c, 1, i, j);
        this.a.m0(y2dVar);
        dr4 dr4Var = this.d;
        v7c v7cVar = this.b;
        v7cVar.g(dr4Var);
        v7cVar.d(y2dVar.e);
    }
}
