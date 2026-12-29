package defpackage;
public final class ew5 implements g9a {
    public final long a;
    public final long b;
    public final int c;
    public final dw5 d;

    public ew5(long j, long j2, long j3) {
        this.d = new dw5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = hwh.a(j3 - j2, j);
    }

    @Override
    public final long a() {
        return this.b;
    }

    @Override
    public final long b(long j) {
        dw5 dw5Var = this.d;
        ne neVar = dw5Var.b;
        if (neVar.b == 0) {
            return -9223372036854775807L;
        }
        return neVar.H(lbf.c(dw5Var.a, j));
    }

    @Override
    public final long c() {
        return this.a;
    }

    @Override
    public final boolean d() {
        return this.d.d();
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final a9a f(long j) {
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
