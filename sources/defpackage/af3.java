package defpackage;

import java.util.List;
public final class af3 implements xb4 {
    public final byte a;
    public final Object b;

    public af3() {
        this.a = (byte) 1;
        this.b = new pp7(dpb.E, 16);
    }

    @Override
    public final xb4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (pp7) this.b;
        }
    }

    @Override
    public final int b(yb4 yb4Var, p31 p31Var) {
        switch (this.a) {
            case 0:
                if (((td3) yb4Var).f(Integer.MAX_VALUE) == -1) {
                    return -1;
                }
                return 0;
            default:
                return ((pp7) this.b).b(yb4Var, p31Var);
        }
    }

    @Override
    public final boolean c(yb4 yb4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((pp7) this.b).c(yb4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                return;
            default:
                ((pp7) this.b).d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        switch (this.a) {
            case 0:
                yr4 yr4Var = fv5.b;
                return gj9.e;
            default:
                return ((pp7) this.b).m;
        }
    }

    @Override
    public final void f(zb4 zb4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                e0f Z0 = zb4Var.Z0(0, 3);
                zb4Var.h1(new pe0(-9223372036854775807L));
                zb4Var.z0();
                et4 et4Var = (et4) obj;
                dt4 a = et4Var.a();
                a.s = xn7.n("text/x-unknown");
                a.k = et4Var.t;
                mob.u(a, Z0);
                return;
            default:
                ((pp7) obj).f(new v87(zb4Var, (byte) 21));
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    public af3(et4 et4Var) {
        this.a = (byte) 0;
        this.b = et4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
