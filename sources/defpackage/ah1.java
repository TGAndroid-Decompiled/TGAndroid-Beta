package defpackage;
public final class ah1 extends cd2 {
    public int W;
    public ct0 X;
    public final ih1 Y;

    public ah1(ih1 ih1Var, gg9 gg9Var, cyb cybVar) {
        super(null, gg9Var, cybVar);
        this.Y = ih1Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        ct0 ct0Var = this.X;
        if (ct0Var != null) {
            bm.r(ct0Var);
        }
        ct0 ct0Var2 = new ct0(this, (byte) 26);
        this.X = ct0Var2;
        bm.f3(ct0Var2);
    }

    @Override
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(ih1.S0, this.W, false);
        }
        ct0 ct0Var = this.X;
        if (ct0Var != null) {
            bm.r(ct0Var);
            this.X = null;
        }
        if (o21.a) {
            cg4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
