package defpackage;

import java.util.List;
public final class od3 implements k94 {
    public final byte a;
    public final Object b;

    public od3() {
        this.a = (byte) 1;
        this.b = new kl7(pjb.B, 16);
    }

    @Override
    public final k94 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (kl7) this.b;
        }
    }

    @Override
    public final int b(l94 l94Var, h21 h21Var) {
        switch (this.a) {
            case 0:
                if (((ic3) l94Var).j(Integer.MAX_VALUE) == -1) {
                    return -1;
                }
                return 0;
            default:
                return ((kl7) this.b).b(l94Var, h21Var);
        }
    }

    @Override
    public final boolean c(l94 l94Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((kl7) this.b).c(l94Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                return;
            default:
                ((kl7) this.b).d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        switch (this.a) {
            case 0:
                mr5 mr5Var = or5.b;
                return zd9.e;
            default:
                return ((kl7) this.b).m;
        }
    }

    @Override
    public final void f(m94 m94Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                x6c c0 = m94Var.c0(0, 3);
                m94Var.f0(new ad0(-9223372036854775807L));
                m94Var.B();
                jq4 jq4Var = (jq4) obj;
                iq4 a = jq4Var.a();
                a.s = oj7.n("text/x-unknown");
                a.k = jq4Var.t;
                ksb.w(a, c0);
                return;
            default:
                ((kl7) obj).f(new xb9(m94Var, (byte) 7));
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    public od3(jq4 jq4Var) {
        this.a = (byte) 0;
        this.b = jq4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
