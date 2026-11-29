package defpackage;

import java.io.IOException;
public final class n73 implements kc6 {
    public final q73 a;

    public n73(q73 q73Var) {
        this.a = q73Var;
    }

    public final void a() {
        long j;
        q73 q73Var = this.a;
        synchronized (bld.b) {
            if (bld.c) {
                j = bld.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        q73Var.N = j;
        q73Var.z(true);
    }

    @Override
    public final lc6 c2(nc6 nc6Var, long j, long j2, IOException iOException, int i) {
        s08 s08Var = (s08) nc6Var;
        q73 q73Var = this.a;
        kq kqVar = q73Var.r;
        hc6 hc6Var = new hc6(s08Var.a, s08Var.b, j);
        v4b v4bVar = s08Var.d;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        kqVar.s(new ic6(hc6Var), s08Var.c, iOException, true);
        q73Var.n.getClass();
        q73Var.y(iOException);
        return oz6.y;
    }

    @Override
    public final void f0(nc6 nc6Var, long j, long j2) {
        s08 s08Var = (s08) nc6Var;
        q73 q73Var = this.a;
        hc6 hc6Var = new hc6(s08Var.a, s08Var.b, j);
        v4b v4bVar = s08Var.d;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        ic6 ic6Var = new ic6(hc6Var);
        q73Var.n.getClass();
        q73Var.r.p(ic6Var, s08Var.c);
        q73Var.N = ((Long) s08Var.f).longValue() - j;
        q73Var.z(true);
    }

    @Override
    public final void w(nc6 nc6Var, long j, long j2, boolean z) {
        this.a.x((s08) nc6Var, j, j2);
    }

    @Override
    public final void R0(nc6 nc6Var, long j, long j2, int i) {
    }
}
