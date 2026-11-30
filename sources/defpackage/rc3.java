package defpackage;

import java.util.List;
public final class rc3 implements n84 {
    public final byte a;
    public final Object b;

    public rc3() {
        this.a = (byte) 1;
        this.b = new ij7(ghb.B, 16);
    }

    @Override
    public final n84 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (ij7) this.b;
        }
    }

    @Override
    public final int b(o84 o84Var, w11 w11Var) {
        switch (this.a) {
            case 0:
                if (((lb3) o84Var).l(Integer.MAX_VALUE) == -1) {
                    return -1;
                }
                return 0;
            default:
                return ((ij7) this.b).b(o84Var, w11Var);
        }
    }

    @Override
    public final boolean c(o84 o84Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((ij7) this.b).c(o84Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                return;
            default:
                ((ij7) this.b).d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        switch (this.a) {
            case 0:
                mp5 mp5Var = op5.b;
                return rb9.e;
            default:
                return ((ij7) this.b).m;
        }
    }

    @Override
    public final void f(p84 p84Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o4c e0 = p84Var.e0(0, 3);
                p84Var.m0(new qc0(-9223372036854775807L));
                p84Var.D();
                ip4 ip4Var = (ip4) obj;
                hp4 a = ip4Var.a();
                a.s = lh7.n("text/x-unknown");
                a.k = ip4Var.t;
                mqb.v(a, e0);
                return;
            default:
                ((ij7) obj).f(new r29(p84Var, (byte) 8));
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    public rc3(ip4 ip4Var) {
        this.a = (byte) 0;
        this.b = ip4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
