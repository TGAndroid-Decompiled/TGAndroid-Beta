package defpackage;

import java.io.IOException;
public final class m83 implements fg6 {
    public final p83 a;

    public m83(p83 p83Var) {
        this.a = p83Var;
    }

    public final void a() {
        long j;
        p83 p83Var = this.a;
        synchronized (vqd.b) {
            if (vqd.c) {
                j = vqd.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        p83Var.N = j;
        p83Var.z(true);
    }

    @Override
    public final gg6 c2(ig6 ig6Var, long j, long j2, IOException iOException, int i) {
        t58 t58Var = (t58) ig6Var;
        p83 p83Var = this.a;
        jq jqVar = p83Var.r;
        cg6 cg6Var = new cg6(t58Var.a, t58Var.b, j);
        hab habVar = t58Var.d;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        jqVar.s(new dg6(cg6Var), t58Var.c, iOException, true);
        p83Var.n.getClass();
        p83Var.y(iOException);
        return x27.y;
    }

    @Override
    public final void e0(ig6 ig6Var, long j, long j2) {
        t58 t58Var = (t58) ig6Var;
        p83 p83Var = this.a;
        cg6 cg6Var = new cg6(t58Var.a, t58Var.b, j);
        hab habVar = t58Var.d;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        p83Var.n.getClass();
        p83Var.r.p(dg6Var, t58Var.c);
        p83Var.N = ((Long) t58Var.f).longValue() - j;
        p83Var.z(true);
    }

    @Override
    public final void h(ig6 ig6Var, long j, long j2, boolean z) {
        this.a.x((t58) ig6Var, j, j2);
    }

    @Override
    public final void J0(ig6 ig6Var, long j, long j2, int i) {
    }
}
