package defpackage;
public final class cw5 implements l7a {
    public final long a;
    public final long b;
    public final int c;
    public final bw5 d;

    public cw5(long j, long j2, long j3) {
        this.d = new bw5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = rsh.a(j3 - j2, j);
    }

    @Override
    public final long a() {
        return this.b;
    }

    @Override
    public final long b(long j) {
        bw5 bw5Var = this.d;
        ne neVar = bw5Var.b;
        if (neVar.b == 0) {
            return -9223372036854775807L;
        }
        return neVar.H(t7f.c(bw5Var.a, j));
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
    public final e7a f(long j) {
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
