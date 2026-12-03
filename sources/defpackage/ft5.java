package defpackage;
public final class ft5 implements o4a {
    public final long a;
    public final long b;
    public final int c;
    public final et5 d;

    public ft5(long j, long j2, long j3) {
        this.d = new et5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = y0f.a(j3 - j2, j);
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
    public final i4a e(long j) {
        return this.d.e(j);
    }

    @Override
    public final long f(long j) {
        et5 et5Var = this.d;
        ld ldVar = et5Var.b;
        if (ldVar.b == 0) {
            return -9223372036854775807L;
        }
        return ldVar.i0(gic.c(et5Var.a, j));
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
