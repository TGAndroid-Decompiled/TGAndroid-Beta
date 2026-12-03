package defpackage;
public final class e5c extends yd3 {
    public Runnable F;
    public int G;
    public final q5c H;

    public e5c(q5c q5cVar) {
        this.H = q5cVar;
    }

    @Override
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                ol.r(runnable);
                this.F = null;
            }
        }
    }

    @Override
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            ol.r(runnable);
            this.F = null;
        }
        d5c d5cVar = new d5c(this, (byte) 0);
        this.F = d5cVar;
        ol.d3(d5cVar);
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            ol.r(runnable);
        }
        d5c d5cVar = new d5c(this, (byte) 1);
        this.F = d5cVar;
        ol.d3(d5cVar);
    }

    @Override
    public final void z(od9 od9Var) {
        q5c q5cVar = this.H;
        n5c n5cVar = q5cVar.d1;
        if (n5cVar == od9Var.a) {
            n5cVar.setTranslationX(0.0f);
            v4c v4cVar = q5cVar.P;
            if (v4cVar != null) {
                v4cVar.G.clear();
            }
            n5c n5cVar2 = q5cVar.d1;
            if (np8.A(n5cVar2)) {
                n5cVar2.setTopicIcon(n5cVar2.d5);
            }
            q5cVar.d1 = null;
        }
    }
}
