package defpackage;
public final class vt1 extends ff2 {
    public Runnable W;
    public final wx1 X;

    public vt1(wx1 wx1Var, wx1 wx1Var2, tt1 tt1Var, z6c z6cVar) {
        super(wx1Var2, tt1Var, z6cVar);
        this.X = wx1Var;
    }

    @Override
    public final void F() {
        wx1 wx1Var = this.X;
        if (wx1Var.pa == -1) {
            wx1Var.pa = wx1Var.getNotificationCenter().p(wx1.de, wx1Var.pa, false);
        }
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            cn.r(runnable);
            this.W = null;
        }
        ut1 ut1Var = new ut1(this, (byte) 0);
        this.W = ut1Var;
        cn.g3(ut1Var);
    }

    @Override
    public final void W() {
        wx1 wx1Var = this.X;
        wx1Var.pa = wx1Var.getNotificationCenter().p(wx1.de, wx1Var.pa, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            cn.r(runnable);
            this.W = null;
        }
        if (e41.a) {
            rk4.b("chatItemAnimator disable notifications");
        }
        o1 o1Var = wx1Var.e0.getAdjustPanLayoutHelper().h;
        cn.r(o1Var);
        o1Var.run();
        e02 e02Var = wx1Var.e0.P4;
        cn.r(e02Var);
        e02Var.run();
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            cn.r(runnable);
        }
        ut1 ut1Var = new ut1(this, (byte) 1);
        this.W = ut1Var;
        cn.g3(ut1Var);
    }
}
