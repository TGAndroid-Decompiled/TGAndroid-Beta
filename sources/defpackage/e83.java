package defpackage;

import java.io.IOException;
public final class e83 implements le6 {
    public final h83 a;

    public e83(h83 h83Var) {
        this.a = h83Var;
    }

    public final void a() {
        long j;
        h83 h83Var = this.a;
        synchronized (qod.b) {
            if (qod.c) {
                j = qod.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        h83Var.N = j;
        h83Var.z(true);
    }

    @Override
    public final me6 c2(oe6 oe6Var, long j, long j2, IOException iOException, int i) {
        i38 i38Var = (i38) oe6Var;
        h83 h83Var = this.a;
        wp wpVar = h83Var.r;
        ie6 ie6Var = new ie6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        wpVar.s(new je6(ie6Var), i38Var.c, iOException, true);
        h83Var.n.getClass();
        h83Var.y(iOException);
        return o17.y;
    }

    @Override
    public final void f0(oe6 oe6Var, long j, long j2) {
        i38 i38Var = (i38) oe6Var;
        h83 h83Var = this.a;
        ie6 ie6Var = new ie6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        h83Var.n.getClass();
        h83Var.r.p(je6Var, i38Var.c);
        h83Var.N = ((Long) i38Var.f).longValue() - j;
        h83Var.z(true);
    }

    @Override
    public final void w(oe6 oe6Var, long j, long j2, boolean z) {
        this.a.x((i38) oe6Var, j, j2);
    }

    @Override
    public final void R0(oe6 oe6Var, long j, long j2, int i) {
    }
}
