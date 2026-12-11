package defpackage;
public final class hs1 extends xc2 {
    public Runnable W;
    public final hw1 X;

    public hs1(hw1 hw1Var, hw1 hw1Var2, fs1 fs1Var, ewb ewbVar) {
        super(hw1Var2, fs1Var, ewbVar);
        this.X = hw1Var;
    }

    @Override
    public final void F() {
        hw1 hw1Var = this.X;
        if (hw1Var.ka == -1) {
            hw1Var.ka = hw1Var.getNotificationCenter().p(hw1.Wd, hw1Var.ka, false);
        }
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            am.r(runnable);
            this.W = null;
        }
        gs1 gs1Var = new gs1(this, (byte) 1);
        this.W = gs1Var;
        am.f3(gs1Var);
    }

    @Override
    public final void V() {
        hw1 hw1Var = this.X;
        hw1Var.ka = hw1Var.getNotificationCenter().p(hw1.Wd, hw1Var.ka, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            am.r(runnable);
            this.W = null;
        }
        if (o21.a) {
            lf4.b("chatItemAnimator disable notifications");
        }
        p1 p1Var = hw1Var.a0.getAdjustPanLayoutHelper().h;
        am.r(p1Var);
        p1Var.run();
        ly1 ly1Var = hw1Var.a0.M4;
        am.r(ly1Var);
        ly1Var.run();
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            am.r(runnable);
        }
        gs1 gs1Var = new gs1(this, (byte) 0);
        this.W = gs1Var;
        am.f3(gs1Var);
    }
}
