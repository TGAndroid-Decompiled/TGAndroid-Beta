package defpackage;
public final class bdc implements Runnable {
    public final byte a;
    public final ldc b;

    public bdc(ldc ldcVar, byte b) {
        this.a = b;
        this.b = ldcVar;
    }

    @Override
    public final void run() {
        cc6 cc6Var;
        byte b = this.a;
        ldc ldcVar = this.b;
        switch (b) {
            case 0:
                ldcVar.P = null;
                ldcVar.j();
                return;
            default:
                long j = ldcVar.b;
                if (!ldcVar.d && ldcVar.y > 0.0f && (cc6Var = (cc6) ldcVar.r.getLayoutManager()) != null && cc6Var.M0() >= ldcVar.s.c.size() - 3) {
                    if (ldcVar.i()) {
                        ldcVar.j();
                        return;
                    }
                    sbc sbcVar = pk7.u1(ldcVar.a).j4;
                    long j2 = -j;
                    if (!sbcVar.f(j2)) {
                        sbcVar.p(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
