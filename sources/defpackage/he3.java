package defpackage;

import java.util.List;
public final class he3 implements ea4 {
    public final byte a;
    public final Object b;

    public he3() {
        this.a = (byte) 1;
        this.b = new mm7(zlb.B, 16);
    }

    @Override
    public final ea4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (mm7) this.b;
        }
    }

    @Override
    public final int b(fa4 fa4Var, u21 u21Var) {
        switch (this.a) {
            case 0:
                if (((bd3) fa4Var).k(Integer.MAX_VALUE) == -1) {
                    return -1;
                }
                return 0;
            default:
                return ((mm7) this.b).b(fa4Var, u21Var);
        }
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((mm7) this.b).c(fa4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                return;
            default:
                ((mm7) this.b).d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        switch (this.a) {
            case 0:
                ps5 ps5Var = rs5.b;
                return yf9.e;
            default:
                return ((mm7) this.b).m;
        }
    }

    @Override
    public final void f(ga4 ga4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                j9c e0 = ga4Var.e0(0, 3);
                ga4Var.m0(new od0(-9223372036854775807L));
                ga4Var.B();
                mr4 mr4Var = (mr4) obj;
                lr4 a = mr4Var.a();
                a.s = uk7.n("text/x-unknown");
                a.k = mr4Var.t;
                wub.w(a, e0);
                return;
            default:
                ((mm7) obj).f(new e59(ga4Var, (byte) 9));
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    public he3(mr4 mr4Var) {
        this.a = (byte) 0;
        this.b = mr4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
