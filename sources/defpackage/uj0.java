package defpackage;
public final class uj0 implements x7a {
    public final wj0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public uj0(wj0 wj0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = wj0Var;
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
    public final w7a f(long j) {
        z7a z7aVar = new z7a(j, vj0.a(this.a.d(j), 0L, this.c, this.d, this.e, this.f));
        return new w7a(z7aVar, z7aVar);
    }

    @Override
    public final long h() {
        return this.b;
    }
}
