package defpackage;
public final class q9c extends ve3 {
    public Runnable F;
    public int G;
    public final bac H;

    public q9c(bac bacVar) {
        this.H = bacVar;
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
        p9c p9cVar = new p9c(this, (byte) 0);
        this.F = p9cVar;
        bm.f3(p9cVar);
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            bm.r(runnable);
        }
        p9c p9cVar = new p9c(this, (byte) 1);
        this.F = p9cVar;
        bm.f3(p9cVar);
    }

    @Override
    public final void z(fh9 fh9Var) {
        bac bacVar = this.H;
        y9c y9cVar = bacVar.d1;
        if (y9cVar == fh9Var.a) {
            y9cVar.setTranslationX(0.0f);
            h9c h9cVar = bacVar.P;
            if (h9cVar != null) {
                h9cVar.G.clear();
            }
            y9c y9cVar2 = bacVar.d1;
            if (dt8.B(y9cVar2)) {
                y9cVar2.setTopicIcon(y9cVar2.c5);
            }
            bacVar.d1 = null;
        }
    }
}
