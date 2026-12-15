package defpackage;

import java.math.RoundingMode;
public final class m7d implements a8a {
    public final hx9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public m7d(hx9 hx9Var, int i, long j, long j2) {
        this.a = hx9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / hx9Var.c;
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
    public final z7a f(long j) {
        hx9 hx9Var = this.a;
        long j2 = (hx9Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long j4 = smc.j(j2, 0L, j3);
        int i = hx9Var.c;
        long j5 = this.c;
        long i2 = i(j4);
        c8a c8aVar = new c8a(i2, (i * j4) + j5);
        if (i2 < j && j4 != j3) {
            long j6 = j4 + 1;
            return new z7a(c8aVar, new c8a(i(j6), (i * j6) + j5));
        }
        return new z7a(c8aVar, c8aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = smc.a;
        return smc.b0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
