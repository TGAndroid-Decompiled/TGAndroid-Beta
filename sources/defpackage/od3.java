package defpackage;

import java.util.List;
public final class od3 implements l94 {
    public final byte a;
    public final Object b;

    public od3() {
        this.a = (byte) 1;
        this.b = new ll7(sjb.B, 16);
    }

    @Override
    public final l94 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (ll7) this.b;
        }
    }

    @Override
    public final int b(m94 m94Var, h21 h21Var) {
        switch (this.a) {
            case 0:
                if (((ic3) m94Var).j(Integer.MAX_VALUE) == -1) {
                    return -1;
                }
                return 0;
            default:
                return ((ll7) this.b).b(m94Var, h21Var);
        }
    }

    @Override
    public final boolean c(m94 m94Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((ll7) this.b).c(m94Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                return;
            default:
                ((ll7) this.b).d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        switch (this.a) {
            case 0:
                nr5 nr5Var = pr5.b;
                return ce9.e;
            default:
                return ((ll7) this.b).m;
        }
    }

    @Override
    public final void f(n94 n94Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                a7c c0 = n94Var.c0(0, 3);
                n94Var.f0(new ad0(-9223372036854775807L));
                n94Var.B();
                kq4 kq4Var = (kq4) obj;
                jq4 a = kq4Var.a();
                a.s = pj7.n("text/x-unknown");
                a.k = kq4Var.t;
                nsb.w(a, c0);
                return;
            default:
                ((ll7) obj).f(new ac9(n94Var, (byte) 7));
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    public od3(kq4 kq4Var) {
        this.a = (byte) 0;
        this.b = kq4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
