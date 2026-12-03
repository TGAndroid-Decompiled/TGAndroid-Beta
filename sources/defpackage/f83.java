package defpackage;

import java.io.IOException;
public final class f83 implements me6 {
    public final i83 a;

    public f83(i83 i83Var) {
        this.a = i83Var;
    }

    public final void a() {
        long j;
        i83 i83Var = this.a;
        synchronized (pod.b) {
            if (pod.c) {
                j = pod.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        i83Var.N = j;
        i83Var.z(true);
    }

    @Override
    public final ne6 c2(pe6 pe6Var, long j, long j2, IOException iOException, int i) {
        i38 i38Var = (i38) pe6Var;
        i83 i83Var = this.a;
        xp xpVar = i83Var.r;
        je6 je6Var = new je6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        xpVar.s(new ke6(je6Var), i38Var.c, iOException, true);
        i83Var.n.getClass();
        i83Var.y(iOException);
        return p17.y;
    }

    @Override
    public final void f0(pe6 pe6Var, long j, long j2) {
        i38 i38Var = (i38) pe6Var;
        i83 i83Var = this.a;
        je6 je6Var = new je6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        i83Var.n.getClass();
        i83Var.r.p(ke6Var, i38Var.c);
        i83Var.N = ((Long) i38Var.f).longValue() - j;
        i83Var.z(true);
    }

    @Override
    public final void w(pe6 pe6Var, long j, long j2, boolean z) {
        this.a.x((i38) pe6Var, j, j2);
    }

    @Override
    public final void R0(pe6 pe6Var, long j, long j2, int i) {
    }
}
