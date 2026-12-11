package defpackage;

import java.math.RoundingMode;
public final class f5d implements q6a {
    public final uv9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public f5d(uv9 uv9Var, int i, long j, long j2) {
        this.a = uv9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / uv9Var.c;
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
    public final p6a f(long j) {
        uv9 uv9Var = this.a;
        long j2 = (uv9Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long j4 = nkc.j(j2, 0L, j3);
        int i = uv9Var.c;
        long j5 = this.c;
        long i2 = i(j4);
        s6a s6aVar = new s6a(i2, (i * j4) + j5);
        if (i2 < j && j4 != j3) {
            long j6 = j4 + 1;
            return new p6a(s6aVar, new s6a(i(j6), (i * j6) + j5));
        }
        return new p6a(s6aVar, s6aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = nkc.a;
        return nkc.b0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
