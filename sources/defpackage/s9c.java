package defpackage;
public final class s9c extends ve3 {
    public Runnable F;
    public int G;
    public final dac H;

    public s9c(dac dacVar) {
        this.H = dacVar;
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
        r9c r9cVar = new r9c(this, (byte) 0);
        this.F = r9cVar;
        bm.f3(r9cVar);
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            bm.r(runnable);
        }
        r9c r9cVar = new r9c(this, (byte) 1);
        this.F = r9cVar;
        bm.f3(r9cVar);
    }

    @Override
    public final void z(hh9 hh9Var) {
        dac dacVar = this.H;
        aac aacVar = dacVar.d1;
        if (aacVar == hh9Var.a) {
            aacVar.setTranslationX(0.0f);
            j9c j9cVar = dacVar.P;
            if (j9cVar != null) {
                j9cVar.G.clear();
            }
            aac aacVar2 = dacVar.d1;
            if (ft8.B(aacVar2)) {
                aacVar2.setTopicIcon(aacVar2.c5);
            }
            dacVar.d1 = null;
        }
    }
}
