package defpackage;

import java.util.List;
public final class he3 implements fa4 {
    public final byte a;
    public final Object b;

    public he3() {
        this.a = (byte) 1;
        this.b = new bm7(mkb.B, 16);
    }

    @Override
    public final fa4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (bm7) this.b;
        }
    }

    @Override
    public final int b(ga4 ga4Var, t21 t21Var) {
        switch (this.a) {
            case 0:
                if (((bd3) ga4Var).k(Integer.MAX_VALUE) == -1) {
                    return -1;
                }
                return 0;
            default:
                return ((bm7) this.b).b(ga4Var, t21Var);
        }
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((bm7) this.b).c(ga4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                return;
            default:
                ((bm7) this.b).d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        switch (this.a) {
            case 0:
                hs5 hs5Var = js5.b;
                return te9.e;
            default:
                return ((bm7) this.b).m;
        }
    }

    @Override
    public final void f(ha4 ha4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v7c e0 = ha4Var.e0(0, 3);
                ha4Var.m0(new nd0(-9223372036854775807L));
                ha4Var.B();
                dr4 dr4Var = (dr4) obj;
                cr4 a = dr4Var.a();
                a.s = jk7.n("text/x-unknown");
                a.k = dr4Var.t;
                utb.v(a, e0);
                return;
            default:
                ((bm7) obj).f(new gw8(ha4Var, (byte) 10));
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    public he3(dr4 dr4Var) {
        this.a = (byte) 0;
        this.b = dr4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
