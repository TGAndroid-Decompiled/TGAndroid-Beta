package defpackage;
public final class o7c extends he3 {
    public Runnable F;
    public int G;
    public final z7c H;

    public o7c(z7c z7cVar) {
        this.H = z7cVar;
    }

    @Override
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                am.r(runnable);
                this.F = null;
            }
        }
    }

    @Override
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            am.r(runnable);
            this.F = null;
        }
        n7c n7cVar = new n7c(this, (byte) 0);
        this.F = n7cVar;
        am.f3(n7cVar);
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            am.r(runnable);
        }
        n7c n7cVar = new n7c(this, (byte) 1);
        this.F = n7cVar;
        am.f3(n7cVar);
    }

    @Override
    public final void z(zf9 zf9Var) {
        z7c z7cVar = this.H;
        w7c w7cVar = z7cVar.d1;
        if (w7cVar == zf9Var.a) {
            w7cVar.setTranslationX(0.0f);
            f7c f7cVar = z7cVar.P;
            if (f7cVar != null) {
                f7cVar.G.clear();
            }
            w7c w7cVar2 = z7cVar.d1;
            if (zr8.A(w7cVar2)) {
                w7cVar2.setTopicIcon(w7cVar2.c5);
            }
            z7cVar.d1 = null;
        }
    }
}
