package defpackage;
public final class a26 implements nha {
    public final long a;
    public final long b;
    public final int c;
    public final z16 d;

    public a26(long j, long j2, long j3) {
        this.d = new z16(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = qif.a(j3 - j2, j);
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
    public final long d(long j) {
        z16 z16Var = this.d;
        re reVar = z16Var.b;
        if (reVar.b == 0) {
            return -9223372036854775807L;
        }
        return reVar.n0(ayc.c(z16Var.a, j));
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final hha f(long j) {
        return this.d.f(j);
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
