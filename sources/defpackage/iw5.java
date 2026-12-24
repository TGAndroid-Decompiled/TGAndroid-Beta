package defpackage;
public final class iw5 implements aaa {
    public final long a;
    public final long b;
    public final int c;
    public final hw5 d;

    public iw5(long j, long j2, long j3) {
        this.d = new hw5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = u8f.a(j3 - j2, j);
    }

    @Override
    public final long a(long j) {
        hw5 hw5Var = this.d;
        qd qdVar = hw5Var.b;
        if (qdVar.b == 0) {
            return -9223372036854775807L;
        }
        return qdVar.h0(spc.c(hw5Var.a, j));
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
    public final u9a f(long j) {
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
