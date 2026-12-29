package defpackage;

import java.io.IOException;
public final class g83 implements kh6 {
    public final j83 a;

    public g83(j83 j83Var) {
        this.a = j83Var;
    }

    @Override
    public final void E(nh6 nh6Var, long j, long j2) {
        w88 w88Var = (w88) nh6Var;
        j83 j83Var = this.a;
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        vbb vbbVar = w88Var.d;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        j83Var.n.getClass();
        j83Var.r.q(ih6Var, w88Var.c);
        j83Var.N = ((Long) w88Var.f).longValue() - j;
        j83Var.z(true);
    }

    public final void a() {
        long j;
        j83 j83Var = this.a;
        synchronized (jjg.b) {
            if (jjg.c) {
                j = jjg.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        j83Var.N = j;
        j83Var.z(true);
    }

    @Override
    public final void i(nh6 nh6Var, long j, long j2, boolean z) {
        this.a.x((w88) nh6Var, j, j2);
    }

    @Override
    public final lh6 o0(nh6 nh6Var, long j, long j2, IOException iOException, int i) {
        w88 w88Var = (w88) nh6Var;
        j83 j83Var = this.a;
        wq wqVar = j83Var.r;
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        vbb vbbVar = w88Var.d;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        wqVar.t(new ih6(hh6Var), w88Var.c, iOException, true);
        j83Var.n.getClass();
        j83Var.y(iOException);
        return d57.y;
    }

    @Override
    public final void R(nh6 nh6Var, long j, long j2, int i) {
    }
}
