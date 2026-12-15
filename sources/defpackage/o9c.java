package defpackage;
public final class o9c extends ve3 {
    public Runnable F;
    public int G;
    public final z9c H;

    public o9c(z9c z9cVar) {
        this.H = z9cVar;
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
        n9c n9cVar = new n9c(this, (byte) 0);
        this.F = n9cVar;
        bm.f3(n9cVar);
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            bm.r(runnable);
        }
        n9c n9cVar = new n9c(this, (byte) 1);
        this.F = n9cVar;
        bm.f3(n9cVar);
    }

    @Override
    public final void z(eh9 eh9Var) {
        z9c z9cVar = this.H;
        w9c w9cVar = z9cVar.d1;
        if (w9cVar == eh9Var.a) {
            w9cVar.setTranslationX(0.0f);
            f9c f9cVar = z9cVar.P;
            if (f9cVar != null) {
                f9cVar.G.clear();
            }
            w9c w9cVar2 = z9cVar.d1;
            if (ct8.B(w9cVar2)) {
                w9cVar2.setTopicIcon(w9cVar2.c5);
            }
            z9cVar.d1 = null;
        }
    }
}
