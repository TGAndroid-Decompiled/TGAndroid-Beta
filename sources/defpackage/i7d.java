package defpackage;

import java.math.RoundingMode;
public final class i7d implements x7a {
    public final ex9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public i7d(ex9 ex9Var, int i, long j, long j2) {
        this.a = ex9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ex9Var.c;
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
    public final w7a f(long j) {
        ex9 ex9Var = this.a;
        long j2 = (ex9Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long j4 = nmc.j(j2, 0L, j3);
        int i = ex9Var.c;
        long j5 = this.c;
        long i2 = i(j4);
        z7a z7aVar = new z7a(i2, (i * j4) + j5);
        if (i2 < j && j4 != j3) {
            long j6 = j4 + 1;
            return new w7a(z7aVar, new z7a(i(j6), (i * j6) + j5));
        }
        return new w7a(z7aVar, z7aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = nmc.a;
        return nmc.b0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
