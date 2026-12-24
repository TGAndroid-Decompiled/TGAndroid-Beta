package defpackage;
public final class hcc extends qe3 {
    public Runnable F;
    public int G;
    public final scc H;

    public hcc(scc sccVar) {
        this.H = sccVar;
    }

    @Override
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                bm.r(runnable);
                this.F = null;
            }
        }
    }

    @Override
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            bm.r(runnable);
            this.F = null;
        }
        gcc gccVar = new gcc(this, (byte) 0);
        this.F = gccVar;
        bm.g3(gccVar);
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            bm.r(runnable);
        }
        gcc gccVar = new gcc(this, (byte) 1);
        this.F = gccVar;
        bm.g3(gccVar);
    }

    @Override
    public final void z(cj9 cj9Var) {
        scc sccVar = this.H;
        pcc pccVar = sccVar.d1;
        if (pccVar == cj9Var.a) {
            pccVar.setTranslationX(0.0f);
            ybc ybcVar = sccVar.P;
            if (ybcVar != null) {
                ybcVar.G.clear();
            }
            pcc pccVar2 = sccVar.d1;
            if (vu8.B(pccVar2)) {
                pccVar2.setTopicIcon(pccVar2.c5);
            }
            sccVar.d1 = null;
        }
    }
}
