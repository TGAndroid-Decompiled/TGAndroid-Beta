package defpackage;

import java.math.RoundingMode;
public final class ozc implements s1a {
    public final ar9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public ozc(ar9 ar9Var, int i, long j, long j2) {
        this.a = ar9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ar9Var.c;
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
    public final r1a e(long j) {
        ar9 ar9Var = this.a;
        long j2 = (ar9Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long j4 = ifc.j(j2, 0L, j3);
        int i = ar9Var.c;
        long j5 = this.c;
        long i2 = i(j4);
        u1a u1aVar = new u1a(i2, (i * j4) + j5);
        if (i2 < j && j4 != j3) {
            long j6 = j4 + 1;
            return new r1a(u1aVar, new u1a(i(j6), (i * j6) + j5));
        }
        return new r1a(u1aVar, u1aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = ifc.a;
        return ifc.b0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
