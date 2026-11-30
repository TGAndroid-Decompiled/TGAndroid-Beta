package defpackage;

import java.io.IOException;
public final class o63 implements pb6 {
    public final r63 a;

    public o63(r63 r63Var) {
        this.a = r63Var;
    }

    public final void a() {
        long j;
        r63 r63Var = this.a;
        synchronized (okd.b) {
            if (okd.c) {
                j = okd.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        r63Var.N = j;
        r63Var.z(true);
    }

    @Override
    public final qb6 c2(sb6 sb6Var, long j, long j2, IOException iOException, int i) {
        g08 g08Var = (g08) sb6Var;
        r63 r63Var = this.a;
        kp kpVar = r63Var.r;
        mb6 mb6Var = new mb6(g08Var.a, g08Var.b, j);
        p4b p4bVar = g08Var.d;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        kpVar.s(new nb6(mb6Var), g08Var.c, iOException, true);
        r63Var.n.getClass();
        r63Var.y(iOException);
        return vy6.y;
    }

    @Override
    public final void f(sb6 sb6Var, long j, long j2, boolean z) {
        this.a.x((g08) sb6Var, j, j2);
    }

    @Override
    public final void f0(sb6 sb6Var, long j, long j2) {
        g08 g08Var = (g08) sb6Var;
        r63 r63Var = this.a;
        mb6 mb6Var = new mb6(g08Var.a, g08Var.b, j);
        p4b p4bVar = g08Var.d;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        nb6 nb6Var = new nb6(mb6Var);
        r63Var.n.getClass();
        r63Var.r.p(nb6Var, g08Var.c);
        r63Var.N = ((Long) g08Var.f).longValue() - j;
        r63Var.z(true);
    }

    @Override
    public final void R0(sb6 sb6Var, long j, long j2, int i) {
    }
}
