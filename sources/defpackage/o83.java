package defpackage;

import java.io.IOException;
public final class o83 implements gg6 {
    public final r83 a;

    public o83(r83 r83Var) {
        this.a = r83Var;
    }

    public final void a() {
        long j;
        r83 r83Var = this.a;
        synchronized (crd.b) {
            if (crd.c) {
                j = crd.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        r83Var.N = j;
        r83Var.z(true);
    }

    @Override
    public final hg6 d2(jg6 jg6Var, long j, long j2, IOException iOException, int i) {
        e68 e68Var = (e68) jg6Var;
        r83 r83Var = this.a;
        jq jqVar = r83Var.r;
        dg6 dg6Var = new dg6(e68Var.a, e68Var.b, j);
        mab mabVar = e68Var.d;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        jqVar.t(new eg6(dg6Var), e68Var.c, iOException, true);
        r83Var.n.getClass();
        r83Var.y(iOException);
        return j37.y;
    }

    @Override
    public final void f0(jg6 jg6Var, long j, long j2) {
        e68 e68Var = (e68) jg6Var;
        r83 r83Var = this.a;
        dg6 dg6Var = new dg6(e68Var.a, e68Var.b, j);
        mab mabVar = e68Var.d;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        r83Var.n.getClass();
        r83Var.r.p(eg6Var, e68Var.c);
        r83Var.N = ((Long) e68Var.f).longValue() - j;
        r83Var.z(true);
    }

    @Override
    public final void h(jg6 jg6Var, long j, long j2, boolean z) {
        this.a.x((e68) jg6Var, j, j2);
    }

    @Override
    public final void Q0(jg6 jg6Var, long j, long j2, int i) {
    }
}
