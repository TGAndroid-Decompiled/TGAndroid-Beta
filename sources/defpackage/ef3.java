package defpackage;

import java.util.List;
public final class ef3 implements za4 {
    public final byte a;
    public final Object b;

    public ef3() {
        this.a = (byte) 1;
        this.b = new io7(kob.B, 16);
    }

    @Override
    public final za4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (io7) this.b;
        }
    }

    @Override
    public final int b(ab4 ab4Var, e31 e31Var) {
        switch (this.a) {
            case 0:
                if (((yd3) ab4Var).k(Integer.MAX_VALUE) == -1) {
                    return -1;
                }
                return 0;
            default:
                return ((io7) this.b).b(ab4Var, e31Var);
        }
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((io7) this.b).c(ab4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                return;
            default:
                ((io7) this.b).d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        switch (this.a) {
            case 0:
                uu5 uu5Var = wu5.b;
                return fi9.e;
            default:
                return ((io7) this.b).m;
        }
    }

    @Override
    public final void f(bb4 bb4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wbc m0 = bb4Var.m0(0, 3);
                bb4Var.w0(new zd0(-9223372036854775807L));
                bb4Var.C();
                fs4 fs4Var = (fs4) obj;
                es4 a = fs4Var.a();
                a.s = qm7.n("text/x-unknown");
                a.k = fs4Var.t;
                c4c.v(a, m0);
                return;
            default:
                ((io7) obj).f(new hx8(bb4Var, (byte) 12));
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    public ef3(fs4 fs4Var) {
        this.a = (byte) 0;
        this.b = fs4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
