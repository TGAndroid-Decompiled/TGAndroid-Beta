package defpackage;
public final class pjc implements Runnable {
    public final byte a;
    public final zjc b;

    public pjc(zjc zjcVar, byte b) {
        this.a = b;
        this.b = zjcVar;
    }

    @Override
    public final void run() {
        bi6 bi6Var;
        byte b = this.a;
        zjc zjcVar = this.b;
        switch (b) {
            case 0:
                zjcVar.S = null;
                zjcVar.j();
                return;
            default:
                long j = zjcVar.b;
                if (!zjcVar.d && zjcVar.y > 0.0f && (bi6Var = (bi6) zjcVar.r.getLayoutManager()) != null && bi6Var.M0() >= zjcVar.s.c.size() - 3) {
                    if (zjcVar.i()) {
                        zjcVar.j();
                        return;
                    }
                    gic gicVar = cq7.w1(zjcVar.a).m4;
                    long j2 = -j;
                    if (!gicVar.f(j2)) {
                        gicVar.p(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
