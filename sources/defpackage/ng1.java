package defpackage;
public final class ng1 extends fc2 {
    public int W;
    public vs0 X;
    public final wg1 Y;

    public ng1(wg1 wg1Var, u99 u99Var, wqb wqbVar) {
        super(null, u99Var, wqbVar);
        this.Y = wg1Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        vs0 vs0Var = this.X;
        if (vs0Var != null) {
            hm.r(vs0Var);
        }
        vs0 vs0Var2 = new vs0(this, (byte) 26);
        this.X = vs0Var2;
        hm.c3(vs0Var2);
    }

    @Override
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(wg1.S0, this.W, false);
        }
        vs0 vs0Var = this.X;
        if (vs0Var != null) {
            hm.r(vs0Var);
            this.X = null;
        }
        if (f21.a) {
            fd4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
