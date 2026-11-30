package defpackage;
public final class e3c extends lc3 {
    public Runnable F;
    public int G;
    public final r3c H;

    public e3c(r3c r3cVar) {
        this.H = r3cVar;
    }

    @Override
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                hl.r(runnable);
                this.F = null;
            }
        }
    }

    @Override
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            hl.r(runnable);
            this.F = null;
        }
        d3c d3cVar = new d3c(this, (byte) 0);
        this.F = d3cVar;
        hl.d3(d3cVar);
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            hl.r(runnable);
        }
        d3c d3cVar = new d3c(this, (byte) 1);
        this.F = d3cVar;
        hl.d3(d3cVar);
    }

    @Override
    public final void z(ub9 ub9Var) {
        r3c r3cVar = this.H;
        n3c n3cVar = r3cVar.d1;
        if (n3cVar == ub9Var.a) {
            n3cVar.setTranslationX(0.0f);
            v2c v2cVar = r3cVar.P;
            if (v2cVar != null) {
                v2cVar.G.clear();
            }
            n3c n3cVar2 = r3cVar.d1;
            if (tn8.A(n3cVar2)) {
                n3cVar2.setTopicIcon(n3cVar2.d5);
            }
            r3cVar.d1 = null;
        }
    }
}
