package defpackage;

import java.io.IOException;
public final class f83 implements gh6 {
    public final i83 a;

    public f83(i83 i83Var) {
        this.a = i83Var;
    }

    @Override
    public final void E(jh6 jh6Var, long j, long j2) {
        e78 e78Var = (e78) jh6Var;
        i83 i83Var = this.a;
        dh6 dh6Var = new dh6(e78Var.a, e78Var.b, j);
        cab cabVar = e78Var.d;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        i83Var.n.getClass();
        i83Var.r.q(eh6Var, e78Var.c);
        i83Var.N = ((Long) e78Var.f).longValue() - j;
        i83Var.z(true);
    }

    public final void a() {
        long j;
        i83 i83Var = this.a;
        synchronized (qfg.b) {
            if (qfg.c) {
                j = qfg.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        i83Var.N = j;
        i83Var.z(true);
    }

    @Override
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        this.a.x((e78) jh6Var, j, j2);
    }

    @Override
    public final hh6 p0(jh6 jh6Var, long j, long j2, IOException iOException, int i) {
        e78 e78Var = (e78) jh6Var;
        i83 i83Var = this.a;
        wq wqVar = i83Var.r;
        dh6 dh6Var = new dh6(e78Var.a, e78Var.b, j);
        cab cabVar = e78Var.d;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        wqVar.t(new eh6(dh6Var), e78Var.c, iOException, true);
        i83Var.n.getClass();
        i83Var.y(iOException);
        return w37.y;
    }

    @Override
    public final void R(jh6 jh6Var, long j, long j2, int i) {
    }
}
