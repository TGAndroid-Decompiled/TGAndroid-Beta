package defpackage;
public final class kj0 implements s1a {
    public final mj0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public kj0(mj0 mj0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = mj0Var;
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
    public final r1a e(long j) {
        u1a u1aVar = new u1a(j, lj0.a(this.a.c(j), 0L, this.c, this.d, this.e, this.f));
        return new r1a(u1aVar, u1aVar);
    }

    @Override
    public final long h() {
        return this.b;
    }
}
