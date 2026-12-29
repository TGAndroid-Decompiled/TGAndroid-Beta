package defpackage;
public final class gs1 extends rc2 {
    public Runnable W;
    public final yv1 X;

    public gs1(yv1 yv1Var, yv1 yv1Var2, es1 es1Var, ule uleVar) {
        super(yv1Var2, es1Var, uleVar);
        this.X = yv1Var;
    }

    @Override
    public final void F() {
        yv1 yv1Var = this.X;
        if (yv1Var.qa == -1) {
            yv1Var.qa = yv1Var.getNotificationCenter().p(yv1.ee, yv1Var.qa, false);
        }
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            nm.r(runnable);
            this.W = null;
        }
        fs1 fs1Var = new fs1(this, (byte) 0);
        this.W = fs1Var;
        nm.h3(fs1Var);
    }

    @Override
    public final void W() {
        yv1 yv1Var = this.X;
        yv1Var.qa = yv1Var.getNotificationCenter().p(yv1.ee, yv1Var.qa, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            nm.r(runnable);
            this.W = null;
        }
        if (z21.a) {
            ug4.b("chatItemAnimator disable notifications");
        }
        o1 o1Var = yv1Var.e0.getAdjustPanLayoutHelper().h;
        nm.r(o1Var);
        o1Var.run();
        fy1 fy1Var = yv1Var.e0.P4;
        nm.r(fy1Var);
        fy1Var.run();
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            nm.r(runnable);
        }
        fs1 fs1Var = new fs1(this, (byte) 1);
        this.W = fs1Var;
        nm.h3(fs1Var);
    }
}
