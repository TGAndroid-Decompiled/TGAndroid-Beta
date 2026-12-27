package defpackage;
public final class j3e extends lh3 {
    public Runnable F;
    public int G;
    public final u3e H;

    public j3e(u3e u3eVar) {
        this.H = u3eVar;
    }

    @Override
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                an.r(runnable);
                this.F = null;
            }
        }
    }

    @Override
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            an.r(runnable);
            this.F = null;
        }
        i3e i3eVar = new i3e(this, (byte) 0);
        this.F = i3eVar;
        an.h3(i3eVar);
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            an.r(runnable);
        }
        i3e i3eVar = new i3e(this, (byte) 1);
        this.F = i3eVar;
        an.h3(i3eVar);
    }

    @Override
    public final void z(pp9 pp9Var) {
        u3e u3eVar = this.H;
        r3e r3eVar = u3eVar.g1;
        if (r3eVar == pp9Var.a) {
            r3eVar.setTranslationX(0.0f);
            a3e a3eVar = u3eVar.S;
            if (a3eVar != null) {
                a3eVar.J.clear();
            }
            r3e r3eVar2 = u3eVar.g1;
            if (g19.B(r3eVar2)) {
                r3eVar2.setTopicIcon(r3eVar2.g5);
            }
            u3eVar.g1 = null;
        }
    }
}
