package defpackage;

import java.util.List;
public final class ne3 implements ia4 {
    public final byte a;
    public final Object b;

    public ne3() {
        this.a = (byte) 1;
        this.b = new sm7(hmb.B, 16);
    }

    @Override
    public final ia4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (sm7) this.b;
        }
    }

    @Override
    public final int b(ja4 ja4Var, z21 z21Var) {
        switch (this.a) {
            case 0:
                if (((hd3) ja4Var).k(Integer.MAX_VALUE) == -1) {
                    return -1;
                }
                return 0;
            default:
                return ((sm7) this.b).b(ja4Var, z21Var);
        }
    }

    @Override
    public final boolean c(ja4 ja4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((sm7) this.b).c(ja4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                return;
            default:
                ((sm7) this.b).d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        switch (this.a) {
            case 0:
                ws5 ws5Var = ys5.b;
                return ig9.e;
            default:
                return ((sm7) this.b).m;
        }
    }

    @Override
    public final void f(ka4 ka4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p9c a0 = ka4Var.a0(0, 3);
                ka4Var.l0(new td0(-9223372036854775807L));
                ka4Var.B();
                or4 or4Var = (or4) obj;
                nr4 a = or4Var.a();
                a.s = al7.n("text/x-unknown");
                a.k = or4Var.t;
                pvb.v(a, a0);
                return;
            default:
                ((sm7) obj).f(new n59(ka4Var, (byte) 9));
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    public ne3(or4 or4Var) {
        this.a = (byte) 0;
        this.b = or4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
