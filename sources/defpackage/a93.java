package defpackage;

import java.io.IOException;
public final class a93 implements bh6 {
    public final d93 a;

    public a93(d93 d93Var) {
        this.a = d93Var;
    }

    public final void a() {
        long j;
        d93 d93Var = this.a;
        synchronized (nsd.b) {
            if (nsd.c) {
                j = nsd.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        d93Var.N = j;
        d93Var.z(true);
    }

    @Override
    public final void i(eh6 eh6Var, long j, long j2, boolean z) {
        this.a.x((u68) eh6Var, j, j2);
    }

    @Override
    public final void l(eh6 eh6Var, long j, long j2) {
        u68 u68Var = (u68) eh6Var;
        d93 d93Var = this.a;
        yg6 yg6Var = new yg6(u68Var.a, u68Var.b, j);
        ubb ubbVar = u68Var.d;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        d93Var.n.getClass();
        d93Var.r.p(zg6Var, u68Var.c);
        d93Var.N = ((Long) u68Var.f).longValue() - j;
        d93Var.z(true);
    }

    @Override
    public final ch6 z(eh6 eh6Var, long j, long j2, IOException iOException, int i) {
        u68 u68Var = (u68) eh6Var;
        d93 d93Var = this.a;
        kq kqVar = d93Var.r;
        yg6 yg6Var = new yg6(u68Var.a, u68Var.b, j);
        ubb ubbVar = u68Var.d;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        kqVar.s(new zg6(yg6Var), u68Var.c, iOException, true);
        d93Var.n.getClass();
        d93Var.y(iOException);
        return s37.y;
    }

    @Override
    public final void r(eh6 eh6Var, long j, long j2, int i) {
    }
}
