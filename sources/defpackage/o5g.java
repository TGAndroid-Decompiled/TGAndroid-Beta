package defpackage;

import java.math.RoundingMode;
public final class o5g implements a3a {
    public final im2 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public o5g(im2 im2Var, int i, long j, long j2) {
        this.a = im2Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / im2Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final z2a f(long j) {
        im2 im2Var = this.a;
        long j2 = (im2Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long k = pjf.k(j2, 0L, j3);
        int i = im2Var.c;
        long j4 = this.c;
        long i2 = i(k);
        c3a c3aVar = new c3a(i2, (i * k) + j4);
        if (i2 < j && k != j3) {
            long j5 = k + 1;
            return new z2a(c3aVar, new c3a(i(j5), (i * j5) + j4));
        }
        return new z2a(c3aVar, c3aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = pjf.a;
        return pjf.g0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
