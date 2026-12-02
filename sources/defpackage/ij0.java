package defpackage;
public final class ij0 implements k4a {
    public final kj0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public ij0(kj0 kj0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = kj0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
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
    public final j4a e(long j) {
        m4a m4aVar = new m4a(j, jj0.a(this.a.d(j), 0L, this.c, this.d, this.e, this.f));
        return new j4a(m4aVar, m4aVar);
    }

    @Override
    public final long h() {
        return this.b;
    }
}
