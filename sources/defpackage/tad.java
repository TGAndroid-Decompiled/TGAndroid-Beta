package defpackage;

import java.math.RoundingMode;
public final class tad implements v9a {
    public final cz9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public tad(cz9 cz9Var, int i, long j, long j2) {
        this.a = cz9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / cz9Var.c;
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
    public final u9a f(long j) {
        cz9 cz9Var = this.a;
        long j2 = (cz9Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long j4 = spc.j(j2, 0L, j3);
        int i = cz9Var.c;
        long j5 = this.c;
        long i2 = i(j4);
        x9a x9aVar = new x9a(i2, (i * j4) + j5);
        if (i2 < j && j4 != j3) {
            long j6 = j4 + 1;
            return new u9a(x9aVar, new x9a(i(j6), (i * j6) + j5));
        }
        return new u9a(x9aVar, x9aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = spc.a;
        return spc.b0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
