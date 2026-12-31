package defpackage;
public final class lr1 extends jb2 {
    public Runnable W;
    public final wu1 X;

    public lr1(wu1 wu1Var, wu1 wu1Var2, jr1 jr1Var, wue wueVar) {
        super(wu1Var2, jr1Var, wueVar);
        this.X = wu1Var;
    }

    @Override
    public final void F() {
        wu1 wu1Var = this.X;
        if (wu1Var.qa == -1) {
            wu1Var.qa = wu1Var.getNotificationCenter().p(wu1.ee, wu1Var.qa, false);
        }
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            pm.r(runnable);
            this.W = null;
        }
        kr1 kr1Var = new kr1(this, (byte) 0);
        this.W = kr1Var;
        pm.h3(kr1Var);
    }

    @Override
    public final void W() {
        wu1 wu1Var = this.X;
        wu1Var.qa = wu1Var.getNotificationCenter().p(wu1.ee, wu1Var.qa, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            pm.r(runnable);
            this.W = null;
        }
        if (n21.a) {
            qe4.b("chatItemAnimator disable notifications");
        }
        o1 o1Var = wu1Var.e0.getAdjustPanLayoutHelper().h;
        pm.r(o1Var);
        o1Var.run();
        ex1 ex1Var = wu1Var.e0.P4;
        pm.r(ex1Var);
        ex1Var.run();
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            pm.r(runnable);
        }
        kr1 kr1Var = new kr1(this, (byte) 1);
        this.W = kr1Var;
        pm.h3(kr1Var);
    }
}
