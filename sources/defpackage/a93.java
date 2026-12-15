package defpackage;

import java.io.IOException;
public final class a93 implements gh6 {
    public final d93 a;

    public a93(d93 d93Var) {
        this.a = d93Var;
    }

    public final void a() {
        long j;
        d93 d93Var = this.a;
        synchronized (btd.b) {
            if (btd.c) {
                j = btd.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        d93Var.N = j;
        d93Var.z(true);
    }

    @Override
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        this.a.x((a78) jh6Var, j, j2);
    }

    @Override
    public final void l(jh6 jh6Var, long j, long j2) {
        a78 a78Var = (a78) jh6Var;
        d93 d93Var = this.a;
        dh6 dh6Var = new dh6(a78Var.a, a78Var.b, j);
        acb acbVar = a78Var.d;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        d93Var.n.getClass();
        d93Var.r.p(eh6Var, a78Var.c);
        d93Var.N = ((Long) a78Var.f).longValue() - j;
        d93Var.z(true);
    }

    @Override
    public final hh6 z(jh6 jh6Var, long j, long j2, IOException iOException, int i) {
        a78 a78Var = (a78) jh6Var;
        d93 d93Var = this.a;
        kq kqVar = d93Var.r;
        dh6 dh6Var = new dh6(a78Var.a, a78Var.b, j);
        acb acbVar = a78Var.d;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        kqVar.s(new eh6(dh6Var), a78Var.c, iOException, true);
        d93Var.n.getClass();
        d93Var.y(iOException);
        return y37.y;
    }

    @Override
    public final void r(jh6 jh6Var, long j, long j2, int i) {
    }
}
