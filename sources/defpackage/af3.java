package defpackage;

import java.util.List;
public final class af3 implements za4 {
    public final byte a;
    public final Object b;

    public af3() {
        this.a = (byte) 1;
        this.b = new qp7(drb.B, 16);
    }

    @Override
    public final za4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (qp7) this.b;
        }
    }

    @Override
    public final int b(ab4 ab4Var, b31 b31Var) {
        switch (this.a) {
            case 0:
                if (((sd3) ab4Var).l(Integer.MAX_VALUE) == -1) {
                    return -1;
                }
                return 0;
            default:
                return ((qp7) this.b).b(ab4Var, b31Var);
        }
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((qp7) this.b).c(ab4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                return;
            default:
                ((qp7) this.b).d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        switch (this.a) {
            case 0:
                jv5 jv5Var = lv5.b;
                return gk9.e;
            default:
                return ((qp7) this.b).m;
        }
    }

    @Override
    public final void f(bb4 bb4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wec r0 = bb4Var.r0(0, 3);
                bb4Var.u0(new zd0(-9223372036854775807L));
                bb4Var.j0();
                is4 is4Var = (is4) obj;
                hs4 a = is4Var.a();
                a.s = yn7.n("text/x-unknown");
                a.k = is4Var.t;
                m0c.v(a, r0);
                return;
            default:
                ((qp7) obj).f(new wh8(bb4Var, (byte) 13));
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    public af3(is4 is4Var) {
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
