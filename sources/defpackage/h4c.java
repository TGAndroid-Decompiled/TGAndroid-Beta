package defpackage;
public final class h4c extends fd3 {
    public Runnable F;
    public int G;
    public final t4c H;

    public h4c(t4c t4cVar) {
        this.H = t4cVar;
    }

    @Override
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                gl.r(runnable);
                this.F = null;
            }
        }
    }

    @Override
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            gl.r(runnable);
            this.F = null;
        }
        g4c g4cVar = new g4c(this, (byte) 0);
        this.F = g4cVar;
        gl.d3(g4cVar);
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            gl.r(runnable);
        }
        g4c g4cVar = new g4c(this, (byte) 1);
        this.F = g4cVar;
        gl.d3(g4cVar);
    }

    @Override
    public final void z(vc9 vc9Var) {
        t4c t4cVar = this.H;
        q4c q4cVar = t4cVar.d1;
        if (q4cVar == vc9Var.a) {
            q4cVar.setTranslationX(0.0f);
            y3c y3cVar = t4cVar.P;
            if (y3cVar != null) {
                y3cVar.G.clear();
            }
            q4c q4cVar2 = t4cVar.d1;
            if (vo8.A(q4cVar2)) {
                q4cVar2.setTopicIcon(q4cVar2.d5);
            }
            t4cVar.d1 = null;
        }
    }
}
