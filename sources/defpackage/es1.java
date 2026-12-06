package defpackage;
public final class es1 extends uc2 {
    public Runnable W;
    public final gw1 X;

    public es1(gw1 gw1Var, gw1 gw1Var2, cs1 cs1Var, nvb nvbVar) {
        super(gw1Var2, cs1Var, nvbVar);
        this.X = gw1Var;
    }

    @Override
    public final void F() {
        gw1 gw1Var = this.X;
        if (gw1Var.ga == -1) {
            gw1Var.ga = gw1Var.getNotificationCenter().p(gw1.Sd, gw1Var.ga, false);
        }
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            ul.r(runnable);
            this.W = null;
        }
        ds1 ds1Var = new ds1(this, (byte) 1);
        this.W = ds1Var;
        ul.e3(ds1Var);
    }

    @Override
    public final void V() {
        gw1 gw1Var = this.X;
        gw1Var.ga = gw1Var.getNotificationCenter().p(gw1.Sd, gw1Var.ga, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            ul.r(runnable);
            this.W = null;
        }
        if (j21.a) {
            if4.b("chatItemAnimator disable notifications");
        }
        p1 p1Var = gw1Var.a0.getAdjustPanLayoutHelper().h;
        ul.r(p1Var);
        p1Var.run();
        ky1 ky1Var = gw1Var.a0.M4;
        ul.r(ky1Var);
        ky1Var.run();
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            ul.r(runnable);
        }
        ds1 ds1Var = new ds1(this, (byte) 0);
        this.W = ds1Var;
        ul.e3(ds1Var);
    }
}
