package defpackage;

import java.io.IOException;
public final class j83 implements bf6 {
    public final m83 a;

    public j83(m83 m83Var) {
        this.a = m83Var;
    }

    public final void a() {
        long j;
        m83 m83Var = this.a;
        synchronized (jqd.b) {
            if (jqd.c) {
                j = jqd.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        m83Var.N = j;
        m83Var.z(true);
    }

    @Override
    public final cf6 b2(ef6 ef6Var, long j, long j2, IOException iOException, int i) {
        w48 w48Var = (w48) ef6Var;
        m83 m83Var = this.a;
        cq cqVar = m83Var.r;
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        q9b q9bVar = w48Var.d;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        cqVar.t(new ze6(ye6Var), w48Var.c, iOException, true);
        m83Var.n.getClass();
        m83Var.y(iOException);
        return f27.y;
    }

    @Override
    public final void e0(ef6 ef6Var, long j, long j2) {
        w48 w48Var = (w48) ef6Var;
        m83 m83Var = this.a;
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        q9b q9bVar = w48Var.d;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        m83Var.n.getClass();
        m83Var.r.p(ze6Var, w48Var.c);
        m83Var.N = ((Long) w48Var.f).longValue() - j;
        m83Var.z(true);
    }

    @Override
    public final void w(ef6 ef6Var, long j, long j2, boolean z) {
        this.a.x((w48) ef6Var, j, j2);
    }

    @Override
    public final void K0(ef6 ef6Var, long j, long j2, int i) {
    }
}
