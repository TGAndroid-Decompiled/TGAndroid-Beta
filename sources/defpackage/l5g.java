package defpackage;

import java.math.RoundingMode;
public final class l5g implements k5g {
    public final y94 a;
    public final m8f b;
    public final im2 c;
    public final qq4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public l5g(y94 y94Var, m8f m8fVar, im2 im2Var, String str, int i) {
        int i2;
        this.a = y94Var;
        this.b = m8fVar;
        this.c = im2Var;
        int i3 = im2Var.a;
        int i4 = im2Var.b;
        int i5 = (im2Var.d * i3) / 8;
        int i6 = im2Var.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 << 3;
            int max = Math.max(i5, i7 / 10);
            this.e = max;
            pq4 pq4Var = new pq4();
            pq4Var.r = rj7.n("audio/wav");
            pq4Var.s = rj7.n(str);
            pq4Var.i = i8;
            pq4Var.j = i8;
            pq4Var.t = max;
            pq4Var.M = i3;
            int i9 = im2Var.f;
            if (i9 == 0) {
                i2 = -1;
            } else {
                i2 = i9 << 2;
            }
            pq4Var.N = i2;
            pq4Var.O = i4;
            pq4Var.P = i;
            this.d = new qq4(pq4Var);
            return;
        }
        throw k48.a("Expected block size: " + i5 + "; got: " + i6, null);
    }

    @Override
    public final boolean a(ec3 ec3Var, long j) {
        int i;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i <= 0 || (i2 = this.g) >= (i3 = this.e)) {
                break;
            }
            int f = this.b.f(ec3Var, (int) Math.min(i3 - i2, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        im2 im2Var = this.c;
        int i4 = im2Var.c;
        int i5 = this.g / i4;
        if (i5 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = im2Var.b;
            String str = pjf.a;
            int i6 = i5 * i4;
            int i7 = this.g - i6;
            this.b.a(j3 + pjf.g0(j4, 1000000L, j5, RoundingMode.DOWN), 1, i6, i7, null);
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
        o5g o5gVar = new o5g(this.c, 1, i, j);
        this.a.S1(o5gVar);
        qq4 qq4Var = this.d;
        m8f m8fVar = this.b;
        m8fVar.g(qq4Var);
        m8fVar.d(o5gVar.e);
    }
}
