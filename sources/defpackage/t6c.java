package defpackage;
public final class t6c extends yd3 {
    public Runnable F;
    public int G;
    public final f7c H;

    public t6c(f7c f7cVar) {
        this.H = f7cVar;
    }

    @Override
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                pl.r(runnable);
                this.F = null;
            }
        }
    }

    @Override
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            pl.r(runnable);
            this.F = null;
        }
        s6c s6cVar = new s6c(this, (byte) 0);
        this.F = s6cVar;
        pl.e3(s6cVar);
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            pl.r(runnable);
        }
        s6c s6cVar = new s6c(this, (byte) 1);
        this.F = s6cVar;
        pl.e3(s6cVar);
    }

    @Override
    public final void z(ue9 ue9Var) {
        f7c f7cVar = this.H;
        c7c c7cVar = f7cVar.d1;
        if (c7cVar == ue9Var.a) {
            c7cVar.setTranslationX(0.0f);
            k6c k6cVar = f7cVar.P;
            if (k6cVar != null) {
                k6cVar.G.clear();
            }
            c7c c7cVar2 = f7cVar.d1;
            if (xq8.A(c7cVar2)) {
                c7cVar2.setTopicIcon(c7cVar2.d5);
            }
            f7cVar.d1 = null;
        }
    }
}
