package defpackage;
public final class i2c extends hd3 {
    public Runnable F;
    public int G;
    public final u2c H;

    public i2c(u2c u2cVar) {
        this.H = u2cVar;
    }

    @Override
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                hm.r(runnable);
                this.F = null;
            }
        }
    }

    @Override
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            hm.r(runnable);
            this.F = null;
        }
        h2c h2cVar = new h2c(this, (byte) 0);
        this.F = h2cVar;
        hm.c3(h2cVar);
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            hm.r(runnable);
        }
        h2c h2cVar = new h2c(this, (byte) 1);
        this.F = h2cVar;
        hm.c3(h2cVar);
    }

    @Override
    public final void z(xa9 xa9Var) {
        u2c u2cVar = this.H;
        r2c r2cVar = u2cVar.d1;
        if (r2cVar == xa9Var.a) {
            r2cVar.setTranslationX(0.0f);
            z1c z1cVar = u2cVar.P;
            if (z1cVar != null) {
                z1cVar.G.clear();
            }
            r2c r2cVar2 = u2cVar.d1;
            if (um8.A(r2cVar2)) {
                r2cVar2.setTopicIcon(r2cVar2.d5);
            }
            u2cVar.d1 = null;
        }
    }
}
