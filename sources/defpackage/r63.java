package defpackage;

import java.io.IOException;
public final class r63 implements wd6 {
    public final u63 a;

    public r63(u63 u63Var) {
        this.a = u63Var;
    }

    @Override
    public final void A(zd6 zd6Var, long j, long j2) {
        m48 m48Var = (m48) zd6Var;
        u63 u63Var = this.a;
        td6 td6Var = new td6(m48Var.a, m48Var.b, j);
        w4b w4bVar = m48Var.d;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        u63Var.n.getClass();
        u63Var.r.r(ud6Var, m48Var.c);
        u63Var.N = ((Long) m48Var.f).longValue() - j;
        u63Var.z(true);
    }

    public final void a() {
        long j;
        u63 u63Var = this.a;
        synchronized (brg.b) {
            if (brg.c) {
                j = brg.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        u63Var.N = j;
        u63Var.z(true);
    }

    @Override
    public final xd6 g0(zd6 zd6Var, long j, long j2, IOException iOException, int i) {
        m48 m48Var = (m48) zd6Var;
        u63 u63Var = this.a;
        yq yqVar = u63Var.r;
        td6 td6Var = new td6(m48Var.a, m48Var.b, j);
        w4b w4bVar = m48Var.d;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        yqVar.u(new ud6(td6Var), m48Var.c, iOException, true);
        u63Var.n.getClass();
        u63Var.y(iOException);
        return f17.y;
    }

    @Override
    public final void t(zd6 zd6Var, long j, long j2, boolean z) {
        this.a.x((m48) zd6Var, j, j2);
    }

    @Override
    public final void Q(zd6 zd6Var, long j, long j2, int i) {
    }
}
