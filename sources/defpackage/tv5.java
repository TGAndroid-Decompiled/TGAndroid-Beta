package defpackage;
public final class tv5 implements z7a {
    public final long a;
    public final long b;
    public final int c;
    public final sv5 d;

    public tv5(long j, long j2, long j3) {
        this.d = new sv5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = c5f.a(j3 - j2, j);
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
    public final long c(long j) {
        sv5 sv5Var = this.d;
        qd qdVar = sv5Var.b;
        if (qdVar.b == 0) {
            return -9223372036854775807L;
        }
        return qdVar.g0(gmc.c(sv5Var.a, j));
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
    public final t7a f(long j) {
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
