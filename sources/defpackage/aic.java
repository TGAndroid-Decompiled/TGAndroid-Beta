package defpackage;
public final class aic extends pg3 {
    public Runnable F;
    public int G;
    public final lic H;

    public aic(lic licVar) {
        this.H = licVar;
    }

    @Override
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                cm.r(runnable);
                this.F = null;
            }
        }
    }

    @Override
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            cm.r(runnable);
            this.F = null;
        }
        zhc zhcVar = new zhc(this, (byte) 0);
        this.F = zhcVar;
        cm.f3(zhcVar);
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            cm.r(runnable);
        }
        zhc zhcVar = new zhc(this, (byte) 1);
        this.F = zhcVar;
        cm.f3(zhcVar);
    }

    @Override
    public final void z(co9 co9Var) {
        lic licVar = this.H;
        iic iicVar = licVar.g1;
        if (iicVar == co9Var.a) {
            iicVar.setTranslationX(0.0f);
            rhc rhcVar = licVar.S;
            if (rhcVar != null) {
                rhcVar.J.clear();
            }
            iic iicVar2 = licVar.g1;
            if (wz8.B(iicVar2)) {
                iicVar2.setTopicIcon(iicVar2.f5);
            }
            licVar.g1 = null;
        }
    }
}
