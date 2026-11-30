package defpackage;
public final class ki0 implements k1a {
    public final mi0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public ki0(mi0 mi0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = mi0Var;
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
    public final j1a e(long j) {
        m1a m1aVar = new m1a(j, li0.a(this.a.c(j), 0L, this.c, this.d, this.e, this.f));
        return new j1a(m1aVar, m1aVar);
    }

    @Override
    public final long h() {
        return this.b;
    }
}
