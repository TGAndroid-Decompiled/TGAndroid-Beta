package defpackage;

import java.math.RoundingMode;
public final class n4d implements s5a {
    public final xu9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public n4d(xu9 xu9Var, int i, long j, long j2) {
        this.a = xu9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / xu9Var.c;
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
    public final r5a e(long j) {
        xu9 xu9Var = this.a;
        long j2 = (xu9Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long j4 = wjc.j(j2, 0L, j3);
        int i = xu9Var.c;
        long j5 = this.c;
        long i2 = i(j4);
        u5a u5aVar = new u5a(i2, (i * j4) + j5);
        if (i2 < j && j4 != j3) {
            long j6 = j4 + 1;
            return new r5a(u5aVar, new u5a(i(j6), (i * j6) + j5));
        }
        return new r5a(u5aVar, u5aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = wjc.a;
        return wjc.b0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
