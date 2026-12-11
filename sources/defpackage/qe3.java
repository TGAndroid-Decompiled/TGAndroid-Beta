package defpackage;

import java.util.List;
public final class qe3 implements la4 {
    public final byte a;
    public final Object b;

    public qe3() {
        this.a = (byte) 1;
        this.b = new ln7(zmb.B, 16);
    }

    @Override
    public final la4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (ln7) this.b;
        }
    }

    @Override
    public final int b(ma4 ma4Var, e31 e31Var) {
        switch (this.a) {
            case 0:
                if (((kd3) ma4Var).k(Integer.MAX_VALUE) == -1) {
                    return -1;
                }
                return 0;
            default:
                return ((ln7) this.b).b(ma4Var, e31Var);
        }
    }

    @Override
    public final boolean c(ma4 ma4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((ln7) this.b).c(ma4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                return;
            default:
                ((ln7) this.b).d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        switch (this.a) {
            case 0:
                zt5 zt5Var = bu5.b;
                return dh9.e;
            default:
                return ((ln7) this.b).m;
        }
    }

    @Override
    public final void f(na4 na4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                dac o0 = na4Var.o0(0, 3);
                na4Var.Q0(new yd0(-9223372036854775807L));
                na4Var.B();
                sr4 sr4Var = (sr4) obj;
                rr4 a = sr4Var.a();
                a.s = tl7.n("text/x-unknown");
                a.k = sr4Var.t;
                gwb.v(a, o0);
                return;
            default:
                ((ln7) obj).f(new tf8(na4Var, (byte) 16));
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    public qe3(sr4 sr4Var) {
        this.a = (byte) 0;
        this.b = sr4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
