package defpackage;

import java.util.List;
public final class ef3 implements cb4 {
    public final byte a;
    public final Object b;

    public ef3() {
        this.a = (byte) 1;
        this.b = new mo7(uob.B, 16);
    }

    @Override
    public final cb4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (mo7) this.b;
        }
    }

    @Override
    public final int b(db4 db4Var, e31 e31Var) {
        switch (this.a) {
            case 0:
                if (((yd3) db4Var).k(Integer.MAX_VALUE) == -1) {
                    return -1;
                }
                return 0;
            default:
                return ((mo7) this.b).b(db4Var, e31Var);
        }
    }

    @Override
    public final boolean c(db4 db4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((mo7) this.b).c(db4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                return;
            default:
                ((mo7) this.b).d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        switch (this.a) {
            case 0:
                xu5 xu5Var = zu5.b;
                return ji9.e;
            default:
                return ((mo7) this.b).m;
        }
    }

    @Override
    public final void f(eb4 eb4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fcc m0 = eb4Var.m0(0, 3);
                eb4Var.w0(new zd0(-9223372036854775807L));
                eb4Var.C();
                is4 is4Var = (is4) obj;
                hs4 a = is4Var.a();
                a.s = um7.n("text/x-unknown");
                a.k = is4Var.t;
                l4c.v(a, m0);
                return;
            default:
                ((mo7) obj).f(new lx8(eb4Var, (byte) 12));
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    public ef3(is4 is4Var) {
        this.a = (byte) 0;
        this.b = is4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
