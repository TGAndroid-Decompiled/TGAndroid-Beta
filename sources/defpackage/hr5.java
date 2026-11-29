package defpackage;
public final class hr5 implements x1a {
    public final long a;
    public final long b;
    public final int c;
    public final gr5 d;

    public hr5(long j, long j2, long j3) {
        this.d = new gr5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = mxe.a(j3 - j2, j);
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
    public final r1a e(long j) {
        return this.d.e(j);
    }

    @Override
    public final long f(long j) {
        gr5 gr5Var = this.d;
        ee eeVar = gr5Var.b;
        if (eeVar.b == 0) {
            return -9223372036854775807L;
        }
        return eeVar.h0(ifc.c(gr5Var.a, j));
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
