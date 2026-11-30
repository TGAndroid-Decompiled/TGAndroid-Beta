package defpackage;

import java.io.IOException;
public final class r63 implements tc6 {
    public final u63 a;

    public r63(u63 u63Var) {
        this.a = u63Var;
    }

    public final void a() {
        long j;
        u63 u63Var = this.a;
        synchronized (lmd.b) {
            if (lmd.c) {
                j = lmd.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        u63Var.N = j;
        u63Var.z(true);
    }

    @Override
    public final uc6 c2(wc6 wc6Var, long j, long j2, IOException iOException, int i) {
        n18 n18Var = (n18) wc6Var;
        u63 u63Var = this.a;
        kp kpVar = u63Var.r;
        qc6 qc6Var = new qc6(n18Var.a, n18Var.b, j);
        v5b v5bVar = n18Var.d;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        kpVar.s(new rc6(qc6Var), n18Var.c, iOException, true);
        u63Var.n.getClass();
        u63Var.y(iOException);
        return wz6.y;
    }

    @Override
    public final void f0(wc6 wc6Var, long j, long j2) {
        n18 n18Var = (n18) wc6Var;
        u63 u63Var = this.a;
        qc6 qc6Var = new qc6(n18Var.a, n18Var.b, j);
        v5b v5bVar = n18Var.d;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        u63Var.n.getClass();
        u63Var.r.p(rc6Var, n18Var.c);
        u63Var.N = ((Long) n18Var.f).longValue() - j;
        u63Var.z(true);
    }

    @Override
    public final void w(wc6 wc6Var, long j, long j2, boolean z) {
        this.a.x((n18) wc6Var, j, j2);
    }

    @Override
    public final void R0(wc6 wc6Var, long j, long j2, int i) {
    }
}
