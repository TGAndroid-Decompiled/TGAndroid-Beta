package defpackage;

import java.math.RoundingMode;
public final class v1d implements q3a {
    public final ys9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public v1d(ys9 ys9Var, int i, long j, long j2) {
        this.a = ys9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ys9Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final p3a e(long j) {
        ys9 ys9Var = this.a;
        long j2 = (ys9Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long j4 = ghc.j(j2, 0L, j3);
        int i = ys9Var.c;
        long j5 = this.c;
        long i2 = i(j4);
        s3a s3aVar = new s3a(i2, (i * j4) + j5);
        if (i2 < j && j4 != j3) {
            long j6 = j4 + 1;
            return new p3a(s3aVar, new s3a(i(j6), (i * j6) + j5));
        }
        return new p3a(s3aVar, s3aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = ghc.a;
        return ghc.b0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
