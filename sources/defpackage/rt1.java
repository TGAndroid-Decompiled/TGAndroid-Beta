package defpackage;
public final class rt1 extends ye2 {
    public Runnable W;
    public final rx1 X;

    public rt1(rx1 rx1Var, rx1 rx1Var2, pt1 pt1Var, krd krdVar) {
        super(rx1Var2, pt1Var, krdVar);
        this.X = rx1Var;
    }

    @Override
    public final void F() {
        rx1 rx1Var = this.X;
        if (rx1Var.qa == -1) {
            rx1Var.qa = rx1Var.getNotificationCenter().p(rx1.ee, rx1Var.qa, false);
        }
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            an.r(runnable);
            this.W = null;
        }
        qt1 qt1Var = new qt1(this, (byte) 0);
        this.W = qt1Var;
        an.h3(qt1Var);
    }

    @Override
    public final void W() {
        rx1 rx1Var = this.X;
        rx1Var.qa = rx1Var.getNotificationCenter().p(rx1.ee, rx1Var.qa, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            an.r(runnable);
            this.W = null;
        }
        if (a41.a) {
            mk4.b("chatItemAnimator disable notifications");
        }
        o1 o1Var = rx1Var.e0.getAdjustPanLayoutHelper().h;
        an.r(o1Var);
        o1Var.run();
        zz1 zz1Var = rx1Var.e0.P4;
        an.r(zz1Var);
        zz1Var.run();
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            an.r(runnable);
        }
        qt1 qt1Var = new qt1(this, (byte) 1);
        this.W = qt1Var;
        an.h3(qt1Var);
    }
}
