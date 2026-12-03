package defpackage;
public final class f5c extends zd3 {
    public Runnable F;
    public int G;
    public final r5c H;

    public f5c(r5c r5cVar) {
        this.H = r5cVar;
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
        e5c e5cVar = new e5c(this, (byte) 0);
        this.F = e5cVar;
        pl.e3(e5cVar);
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            pl.r(runnable);
        }
        e5c e5cVar = new e5c(this, (byte) 1);
        this.F = e5cVar;
        pl.e3(e5cVar);
    }

    @Override
    public final void z(pd9 pd9Var) {
        r5c r5cVar = this.H;
        o5c o5cVar = r5cVar.d1;
        if (o5cVar == pd9Var.a) {
            o5cVar.setTranslationX(0.0f);
            w4c w4cVar = r5cVar.P;
            if (w4cVar != null) {
                w4cVar.G.clear();
            }
            o5c o5cVar2 = r5cVar.d1;
            if (op8.A(o5cVar2)) {
                o5cVar2.setTopicIcon(o5cVar2.d5);
            }
            r5cVar.d1 = null;
        }
    }
}
