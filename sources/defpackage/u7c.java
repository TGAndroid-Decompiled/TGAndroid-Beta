package defpackage;
public final class u7c extends je3 {
    public Runnable F;
    public int G;
    public final f8c H;

    public u7c(f8c f8cVar) {
        this.H = f8cVar;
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
        t7c t7cVar = new t7c(this, (byte) 0);
        this.F = t7cVar;
        bm.f3(t7cVar);
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            bm.r(runnable);
        }
        t7c t7cVar = new t7c(this, (byte) 1);
        this.F = t7cVar;
        bm.f3(t7cVar);
    }

    @Override
    public final void z(ig9 ig9Var) {
        f8c f8cVar = this.H;
        c8c c8cVar = f8cVar.d1;
        if (c8cVar == ig9Var.a) {
            c8cVar.setTranslationX(0.0f);
            l7c l7cVar = f8cVar.P;
            if (l7cVar != null) {
                l7cVar.G.clear();
            }
            c8c c8cVar2 = f8cVar.d1;
            if (js8.A(c8cVar2)) {
                c8cVar2.setTopicIcon(c8cVar2.c5);
            }
            f8cVar.d1 = null;
        }
    }
}
