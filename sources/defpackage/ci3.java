package defpackage;

import java.util.List;
public final class ci3 implements tf4 {
    public final byte a;
    public final Object b;

    public ci3() {
        this.a = (byte) 1;
        this.b = new rv7(yyb.E, 16);
    }

    @Override
    public final tf4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (rv7) this.b;
        }
    }

    @Override
    public final int b(uf4 uf4Var, w41 w41Var) {
        switch (this.a) {
            case 0:
                if (((xg3) uf4Var).g(Integer.MAX_VALUE) == -1) {
                    return -1;
                }
                return 0;
            default:
                return ((rv7) this.b).b(uf4Var, w41Var);
        }
    }

    @Override
    public final boolean c(uf4 uf4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((rv7) this.b).c(uf4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                return;
            default:
                ((rv7) this.b).d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        switch (this.a) {
            case 0:
                bw4 bw4Var = b16.b;
                return zq9.e;
            default:
                return ((rv7) this.b).m;
        }
    }

    @Override
    public final void f(vf4 vf4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vmc n1 = vf4Var.n1(0, 3);
                vf4Var.A1(new kf0(-9223372036854775807L));
                vf4Var.a0();
                ix4 ix4Var = (ix4) obj;
                hx4 a = ix4Var.a();
                a.s = zt7.n("text/x-unknown");
                a.k = ix4Var.t;
                xyb.t(a, n1);
                return;
            default:
                ((rv7) obj).f(new eg9(vf4Var, (byte) 9));
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    public ci3(ix4 ix4Var) {
        this.a = (byte) 0;
        this.b = ix4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
