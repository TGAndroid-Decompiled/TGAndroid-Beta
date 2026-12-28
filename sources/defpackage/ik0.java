package defpackage;
public final class ik0 implements f7a {
    public final kk0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public ik0(kk0 kk0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = kk0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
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
    public final e7a f(long j) {
        h7a h7aVar = new h7a(j, jk0.a(this.a.g(j), 0L, this.c, this.d, this.e, this.f));
        return new e7a(h7aVar, h7aVar);
    }

    @Override
    public final long h() {
        return this.b;
    }
}
