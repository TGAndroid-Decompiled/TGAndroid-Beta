package defpackage;
public final class ot5 implements x5a {
    public final long a;
    public final long b;
    public final int c;
    public final nt5 d;

    public ot5(long j, long j2, long j3) {
        this.d = new nt5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = p2f.a(j3 - j2, j);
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
    public final r5a e(long j) {
        return this.d.e(j);
    }

    @Override
    public final long f(long j) {
        nt5 nt5Var = this.d;
        md mdVar = nt5Var.b;
        if (mdVar.b == 0) {
            return -9223372036854775807L;
        }
        return mdVar.i0(wjc.c(nt5Var.a, j));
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
