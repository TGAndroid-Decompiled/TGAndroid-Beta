package defpackage;
public final class fl0 implements iga {
    public final hl0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public fl0(hl0 hl0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = hl0Var;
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
    public final boolean e() {
        return false;
    }

    @Override
    public final hga f(long j) {
        kga kgaVar = new kga(j, gl0.a(this.a.c(j), 0L, this.c, this.d, this.e, this.f));
        return new hga(kgaVar, kgaVar);
    }

    @Override
    public final long h() {
        return this.b;
    }
}
