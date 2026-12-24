package defpackage;
public final class as1 extends bd2 {
    public Runnable W;
    public final zv1 X;

    public as1(zv1 zv1Var, zv1 zv1Var2, yr1 yr1Var, k0c k0cVar) {
        super(zv1Var2, yr1Var, k0cVar);
        this.X = zv1Var;
    }

    @Override
    public final void F() {
        zv1 zv1Var = this.X;
        if (zv1Var.la == -1) {
            zv1Var.la = zv1Var.getNotificationCenter().p(zv1.Yd, zv1Var.la, false);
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
        zr1 zr1Var = new zr1(this, (byte) 0);
        this.W = zr1Var;
        bm.g3(zr1Var);
    }

    @Override
    public final void V() {
        zv1 zv1Var = this.X;
        zv1Var.la = zv1Var.getNotificationCenter().p(zv1.Yd, zv1Var.la, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        if (l21.a) {
            zf4.b("chatItemAnimator disable notifications");
        }
        p1 p1Var = zv1Var.b0.getAdjustPanLayoutHelper().h;
        bm.r(p1Var);
        p1Var.run();
        ey1 ey1Var = zv1Var.b0.M4;
        bm.r(ey1Var);
        ey1Var.run();
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
        }
        zr1 zr1Var = new zr1(this, (byte) 1);
        this.W = zr1Var;
        bm.g3(zr1Var);
    }
}
