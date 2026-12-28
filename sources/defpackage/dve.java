package defpackage;
public final class dve implements Runnable {
    public final byte a;
    public final nve b;

    public dve(nve nveVar, byte b) {
        this.a = b;
        this.b = nveVar;
    }

    @Override
    public final void run() {
        tb6 tb6Var;
        byte b = this.a;
        nve nveVar = this.b;
        switch (b) {
            case 0:
                nveVar.S = null;
                nveVar.j();
                return;
            default:
                long j = nveVar.b;
                if (!nveVar.d && nveVar.y > 0.0f && (tb6Var = (tb6) nveVar.r.getLayoutManager()) != null && tb6Var.M0() >= nveVar.s.c.size() - 3) {
                    if (nveVar.i()) {
                        nveVar.j();
                        return;
                    }
                    tte tteVar = gj7.w1(nveVar.a).m4;
                    long j2 = -j;
                    if (!tteVar.f(j2)) {
                        tteVar.p(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
