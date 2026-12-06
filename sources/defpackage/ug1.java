package defpackage;
public final class ug1 extends uc2 {
    public int W;
    public ys0 X;
    public final dh1 Y;

    public ug1(dh1 dh1Var, ce9 ce9Var, nvb nvbVar) {
        super(null, ce9Var, nvbVar);
        this.Y = dh1Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        ys0 ys0Var = this.X;
        if (ys0Var != null) {
            ul.r(ys0Var);
        }
        ys0 ys0Var2 = new ys0(this, (byte) 26);
        this.X = ys0Var2;
        ul.e3(ys0Var2);
    }

    @Override
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(dh1.S0, this.W, false);
        }
        ys0 ys0Var = this.X;
        if (ys0Var != null) {
            ul.r(ys0Var);
            this.X = null;
        }
        if (j21.a) {
            if4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
