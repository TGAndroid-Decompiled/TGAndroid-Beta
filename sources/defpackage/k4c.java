package defpackage;
public final class k4c extends fd3 {
    public Runnable F;
    public int G;
    public final w4c H;

    public k4c(w4c w4cVar) {
        this.H = w4cVar;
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
        j4c j4cVar = new j4c(this, (byte) 0);
        this.F = j4cVar;
        gl.d3(j4cVar);
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            gl.r(runnable);
        }
        j4c j4cVar = new j4c(this, (byte) 1);
        this.F = j4cVar;
        gl.d3(j4cVar);
    }

    @Override
    public final void z(yc9 yc9Var) {
        w4c w4cVar = this.H;
        t4c t4cVar = w4cVar.d1;
        if (t4cVar == yc9Var.a) {
            t4cVar.setTranslationX(0.0f);
            b4c b4cVar = w4cVar.P;
            if (b4cVar != null) {
                b4cVar.G.clear();
            }
            t4c t4cVar2 = w4cVar.d1;
            if (yo8.A(t4cVar2)) {
                t4cVar2.setTopicIcon(t4cVar2.d5);
            }
            w4cVar.d1 = null;
        }
    }
}
