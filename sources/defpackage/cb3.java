package defpackage;

import java.io.IOException;
public final class cb3 implements mn6 {
    public final fb3 a;

    public cb3(fb3 fb3Var) {
        this.a = fb3Var;
    }

    @Override
    public final void G(pn6 pn6Var, long j, long j2) {
        ye8 ye8Var = (ye8) pn6Var;
        fb3 fb3Var = this.a;
        jn6 jn6Var = new jn6(ye8Var.a, ye8Var.b, j);
        jlb jlbVar = ye8Var.d;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        fb3Var.n.getClass();
        fb3Var.r.q(kn6Var, ye8Var.c);
        fb3Var.N = ((Long) ye8Var.f).longValue() - j;
        fb3Var.z(true);
    }

    @Override
    public final nn6 N0(pn6 pn6Var, long j, long j2, IOException iOException, int i) {
        ye8 ye8Var = (ye8) pn6Var;
        fb3 fb3Var = this.a;
        jr jrVar = fb3Var.r;
        jn6 jn6Var = new jn6(ye8Var.a, ye8Var.b, j);
        jlb jlbVar = ye8Var.d;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        jrVar.t(new kn6(jn6Var), ye8Var.c, iOException, true);
        fb3Var.n.getClass();
        fb3Var.y(iOException);
        return ta7.y;
    }

    public final void a() {
        long j;
        fb3 fb3Var = this.a;
        synchronized (jpf.b) {
            if (jpf.c) {
                j = jpf.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        fb3Var.N = j;
        fb3Var.z(true);
    }

    @Override
    public final void p(pn6 pn6Var, long j, long j2, boolean z) {
        this.a.x((ye8) pn6Var, j, j2);
    }

    @Override
    public final void w0(pn6 pn6Var, long j, long j2, int i) {
    }
}
