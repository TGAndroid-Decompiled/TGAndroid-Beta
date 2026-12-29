package defpackage;
public final class ik0 implements b9a {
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
    public final a9a f(long j) {
        d9a d9aVar = new d9a(j, jk0.a(this.a.g(j), 0L, this.c, this.d, this.e, this.f));
        return new a9a(d9aVar, d9aVar);
    }

    @Override
    public final long h() {
        return this.b;
    }
}
