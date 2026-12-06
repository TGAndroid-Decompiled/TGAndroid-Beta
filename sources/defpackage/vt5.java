package defpackage;
public final class vt5 implements h6a {
    public final long a;
    public final long b;
    public final int c;
    public final ut5 d;

    public vt5(long j, long j2, long j3) {
        this.d = new ut5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = t2f.a(j3 - j2, j);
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
    public final boolean d() {
        return false;
    }

    @Override
    public final long e(long j) {
        ut5 ut5Var = this.d;
        rd rdVar = ut5Var.b;
        if (rdVar.b == 0) {
            return -9223372036854775807L;
        }
        return rdVar.i0(dkc.c(ut5Var.a, j));
    }

    @Override
    public final b6a f(long j) {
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
