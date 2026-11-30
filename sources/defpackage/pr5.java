package defpackage;
public final class pr5 implements w2a {
    public final long a;
    public final long b;
    public final int c;
    public final or5 d;

    public pr5(long j, long j2, long j3) {
        this.d = new or5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = xye.a(j3 - j2, j);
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
    public final q2a e(long j) {
        return this.d.e(j);
    }

    @Override
    public final long f(long j) {
        or5 or5Var = this.d;
        ed edVar = or5Var.b;
        if (edVar.b == 0) {
            return -9223372036854775807L;
        }
        return edVar.h0(egc.c(or5Var.a, j));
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
