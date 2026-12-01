package defpackage;
public final class ls5 implements z3a {
    public final long a;
    public final long b;
    public final int c;
    public final ks5 d;

    public ls5(long j, long j2, long j3) {
        this.d = new ks5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = b0f.a(j3 - j2, j);
    }

    @Override
    public final long a() {
        return this.b;
    }

    @Override
    public final long b() {
        return this.a;
    }

    @Override
    public final boolean c() {
        return this.d.c();
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final t3a e(long j) {
        return this.d.e(j);
    }

    @Override
    public final long f(long j) {
        ks5 ks5Var = this.d;
        dd ddVar = ks5Var.b;
        if (ddVar.b == 0) {
            return -9223372036854775807L;
        }
        return ddVar.h0(mhc.c(ks5Var.a, j));
    }

    @Override
    public final int g() {
        return this.c;
    }

    @Override
    public final long h() {
        return this.d.c;
    }
}
