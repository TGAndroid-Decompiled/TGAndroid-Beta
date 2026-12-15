package defpackage;

import java.util.List;
public final class ef3 implements bb4 {
    public final byte a;
    public final Object b;

    public ef3() {
        this.a = (byte) 1;
        this.b = new lo7(rob.B, 16);
    }

    @Override
    public final bb4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (lo7) this.b;
        }
    }

    @Override
    public final int b(cb4 cb4Var, e31 e31Var) {
        switch (this.a) {
            case 0:
                if (((yd3) cb4Var).k(Integer.MAX_VALUE) == -1) {
                    return -1;
                }
                return 0;
            default:
                return ((lo7) this.b).b(cb4Var, e31Var);
        }
    }

    @Override
    public final boolean c(cb4 cb4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((lo7) this.b).c(cb4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                return;
            default:
                ((lo7) this.b).d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        switch (this.a) {
            case 0:
                wu5 wu5Var = yu5.b;
                return ii9.e;
            default:
                return ((lo7) this.b).m;
        }
    }

    @Override
    public final void f(db4 db4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                dcc m0 = db4Var.m0(0, 3);
                db4Var.w0(new zd0(-9223372036854775807L));
                db4Var.C();
                hs4 hs4Var = (hs4) obj;
                gs4 a = hs4Var.a();
                a.s = tm7.n("text/x-unknown");
                a.k = hs4Var.t;
                j4c.v(a, m0);
                return;
            default:
                ((lo7) obj).f(new kx8(db4Var, (byte) 12));
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    public ef3(hs4 hs4Var) {
        this.a = (byte) 0;
        this.b = hs4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
