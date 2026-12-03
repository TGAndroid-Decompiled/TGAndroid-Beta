package defpackage;
public final class pg1 extends qc2 {
    public int W;
    public ts0 X;
    public final yg1 Y;

    public pg1(yg1 yg1Var, mc9 mc9Var, stb stbVar) {
        super(null, mc9Var, stbVar);
        this.Y = yg1Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        ts0 ts0Var = this.X;
        if (ts0Var != null) {
            pl.r(ts0Var);
        }
        ts0 ts0Var2 = new ts0(this, (byte) 26);
        this.X = ts0Var2;
        pl.e3(ts0Var2);
    }

    @Override
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(yg1.S0, this.W, false);
        }
        ts0 ts0Var = this.X;
        if (ts0Var != null) {
            pl.r(ts0Var);
            this.X = null;
        }
        if (e21.a) {
            ve4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
