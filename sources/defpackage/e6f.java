package defpackage;
public final class e6f extends ad3 {
    public Runnable F;
    public int G;
    public final l6f H;

    public e6f(l6f l6fVar) {
        this.H = l6fVar;
    }

    @Override
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                pm.r(runnable);
                this.F = null;
            }
        }
    }

    @Override
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            pm.r(runnable);
            this.F = null;
        }
        d6f d6fVar = new d6f(this, (byte) 0);
        this.F = d6fVar;
        pm.h3(d6fVar);
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            pm.r(runnable);
        }
        d6f d6fVar = new d6f(this, (byte) 1);
        this.F = d6fVar;
        pm.h3(d6fVar);
    }

    @Override
    public final void z(rc9 rc9Var) {
        l6f l6fVar = this.H;
        j6f j6fVar = l6fVar.g1;
        if (j6fVar == rc9Var.a) {
            j6fVar.setTranslationX(0.0f);
            x5f x5fVar = l6fVar.S;
            if (x5fVar != null) {
                x5fVar.J.clear();
            }
            j6f j6fVar2 = l6fVar.g1;
            if (qp8.B(j6fVar2)) {
                j6fVar2.setTopicIcon(j6fVar2.g5);
            }
            l6fVar.g1 = null;
        }
    }
}
