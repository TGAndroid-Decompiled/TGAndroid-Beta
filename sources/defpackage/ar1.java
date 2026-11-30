package defpackage;
public final class ar1 extends jb2 {
    public Runnable W;
    public final cv1 X;

    public ar1(cv1 cv1Var, cv1 cv1Var2, yq1 yq1Var, trb trbVar) {
        super(cv1Var2, yq1Var, trbVar);
        this.X = cv1Var;
    }

    @Override
    public final void F() {
        cv1 cv1Var = this.X;
        if (cv1Var.ga == -1) {
            cv1Var.ga = cv1Var.getNotificationCenter().p(cv1.Kd, cv1Var.ga, false);
        }
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            hl.r(runnable);
            this.W = null;
        }
        zq1 zq1Var = new zq1(this, (byte) 1);
        this.W = zq1Var;
        hl.d3(zq1Var);
    }

    @Override
    public final void V() {
        cv1 cv1Var = this.X;
        cv1Var.ga = cv1Var.getNotificationCenter().p(cv1.Kd, cv1Var.ga, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            hl.r(runnable);
            this.W = null;
        }
        if (g11.a) {
            ed4.b("chatItemAnimator disable notifications");
        }
        p1 p1Var = cv1Var.a0.getAdjustPanLayoutHelper().h;
        hl.r(p1Var);
        p1Var.run();
        gx1 gx1Var = cv1Var.a0.M4;
        hl.r(gx1Var);
        gx1Var.run();
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            hl.r(runnable);
        }
        zq1 zq1Var = new zq1(this, (byte) 0);
        this.W = zq1Var;
        hl.d3(zq1Var);
    }
}
