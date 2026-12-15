package defpackage;
public final class gs1 extends cd2 {
    public Runnable W;
    public final gw1 X;

    public gs1(gw1 gw1Var, gw1 gw1Var2, es1 es1Var, rxb rxbVar) {
        super(gw1Var2, es1Var, rxbVar);
        this.X = gw1Var;
    }

    @Override
    public final void F() {
        gw1 gw1Var = this.X;
        if (gw1Var.ja == -1) {
            gw1Var.ja = gw1Var.getNotificationCenter().p(gw1.Vd, gw1Var.ja, false);
        }
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        fs1 fs1Var = new fs1(this, (byte) 1);
        this.W = fs1Var;
        bm.f3(fs1Var);
    }

    @Override
    public final void V() {
        gw1 gw1Var = this.X;
        gw1Var.ja = gw1Var.getNotificationCenter().p(gw1.Vd, gw1Var.ja, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        if (o21.a) {
            zf4.b("chatItemAnimator disable notifications");
        }
        p1 p1Var = gw1Var.a0.getAdjustPanLayoutHelper().h;
        bm.r(p1Var);
        p1Var.run();
        ly1 ly1Var = gw1Var.a0.M4;
        bm.r(ly1Var);
        ly1Var.run();
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
        }
        fs1 fs1Var = new fs1(this, (byte) 0);
        this.W = fs1Var;
        bm.f3(fs1Var);
    }
}
