package defpackage;

import java.util.List;
public final class jd3 implements w94 {
    public final byte a;
    public final Object b;

    public jd3() {
        this.a = (byte) 1;
        this.b = new jl7(shb.E, 16);
    }

    @Override
    public final w94 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (jl7) this.b;
        }
    }

    @Override
    public final int b(x94 x94Var, d31 d31Var) {
        switch (this.a) {
            case 0:
                if (((ec3) x94Var).h(Integer.MAX_VALUE) == -1) {
                    return -1;
                }
                return 0;
            default:
                return ((jl7) this.b).b(x94Var, d31Var);
        }
    }

    @Override
    public final boolean c(x94 x94Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((jl7) this.b).c(x94Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                return;
            default:
                ((jl7) this.b).d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        switch (this.a) {
            case 0:
                mp4 mp4Var = vr5.b;
                return wd9.e;
            default:
                return ((jl7) this.b).m;
        }
    }

    @Override
    public final void f(y94 y94Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                m8f D1 = y94Var.D1(0, 3);
                y94Var.S1(new ke0(-9223372036854775807L));
                y94Var.O0();
                qq4 qq4Var = (qq4) obj;
                pq4 a = qq4Var.a();
                a.s = rj7.n("text/x-unknown");
                a.k = qq4Var.t;
                loa.t(a, D1);
                return;
            default:
                ((jl7) obj).f(new g88(y94Var, (byte) 20));
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    public jd3(qq4 qq4Var) {
        this.a = (byte) 0;
        this.b = qq4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
