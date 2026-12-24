package defpackage;

import java.io.IOException;
public final class v83 implements sh6 {
    public final y83 a;

    public v83(y83 y83Var) {
        this.a = y83Var;
    }

    @Override
    public final th6 K(vh6 vh6Var, long j, long j2, IOException iOException, int i) {
        r88 r88Var = (r88) vh6Var;
        y83 y83Var = this.a;
        kq kqVar = y83Var.r;
        ph6 ph6Var = new ph6(r88Var.a, r88Var.b, j);
        udb udbVar = r88Var.d;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        kqVar.t(new qh6(ph6Var), r88Var.c, iOException, true);
        y83Var.n.getClass();
        y83Var.y(iOException);
        return b57.y;
    }

    public final void a() {
        long j;
        y83 y83Var = this.a;
        synchronized (gwd.b) {
            if (gwd.c) {
                j = gwd.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        y83Var.N = j;
        y83Var.z(true);
    }

    @Override
    public final void d(vh6 vh6Var, long j, long j2, boolean z) {
        this.a.x((r88) vh6Var, j, j2);
    }

    @Override
    public final void m(vh6 vh6Var, long j, long j2) {
        r88 r88Var = (r88) vh6Var;
        y83 y83Var = this.a;
        ph6 ph6Var = new ph6(r88Var.a, r88Var.b, j);
        udb udbVar = r88Var.d;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        y83Var.n.getClass();
        y83Var.r.q(qh6Var, r88Var.c);
        y83Var.N = ((Long) r88Var.f).longValue() - j;
        y83Var.z(true);
    }

    @Override
    public final void u(vh6 vh6Var, long j, long j2, int i) {
    }
}
