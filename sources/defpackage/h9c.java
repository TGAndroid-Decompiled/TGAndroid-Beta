package defpackage;
public final class h9c extends ve3 {
    public Runnable F;
    public int G;
    public final s9c H;

    public h9c(s9c s9cVar) {
        this.H = s9cVar;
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
        g9c g9cVar = new g9c(this, (byte) 0);
        this.F = g9cVar;
        bm.f3(g9cVar);
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            bm.r(runnable);
        }
        g9c g9cVar = new g9c(this, (byte) 1);
        this.F = g9cVar;
        bm.f3(g9cVar);
    }

    @Override
    public final void z(bh9 bh9Var) {
        s9c s9cVar = this.H;
        p9c p9cVar = s9cVar.d1;
        if (p9cVar == bh9Var.a) {
            p9cVar.setTranslationX(0.0f);
            y8c y8cVar = s9cVar.P;
            if (y8cVar != null) {
                y8cVar.G.clear();
            }
            p9c p9cVar2 = s9cVar.d1;
            if (zs8.B(p9cVar2)) {
                p9cVar2.setTopicIcon(p9cVar2.c5);
            }
            s9cVar.d1 = null;
        }
    }
}
