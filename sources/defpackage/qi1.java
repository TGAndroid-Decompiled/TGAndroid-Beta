package defpackage;
public final class qi1 extends ff2 {
    public int W;
    public pu0 X;
    public final yi1 Y;

    public qi1(yi1 yi1Var, un9 un9Var, z6c z6cVar) {
        super(null, un9Var, z6cVar);
        this.Y = yi1Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        pu0 pu0Var = this.X;
        if (pu0Var != null) {
            cn.r(pu0Var);
        }
        pu0 pu0Var2 = new pu0(this, (byte) 27);
        this.X = pu0Var2;
        cn.g3(pu0Var2);
    }

    @Override
    public final void W() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(yi1.V0, this.W, false);
        }
        pu0 pu0Var = this.X;
        if (pu0Var != null) {
            cn.r(pu0Var);
            this.X = null;
        }
        if (e41.a) {
            rk4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
