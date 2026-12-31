package defpackage;
public final class us5 implements f3a {
    public final long a;
    public final long b;
    public final int c;
    public final ts5 d;

    public us5(long j, long j2, long j3) {
        this.d = new ts5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = o4i.a(j3 - j2, j);
    }

    @Override
    public final long a(long j) {
        ts5 ts5Var = this.d;
        pe peVar = ts5Var.b;
        if (peVar.b == 0) {
            return -9223372036854775807L;
        }
        return peVar.G(pjf.c(ts5Var.a, j));
    }

    @Override
    public final long b() {
        return this.b;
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
    public final z2a f(long j) {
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
