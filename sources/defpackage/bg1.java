package defpackage;
public final class bg1 extends cc2 {
    public int W;
    public gs0 X;
    public final kg1 Y;

    public bg1(kg1 kg1Var, tb9 tb9Var, ysb ysbVar) {
        super(null, tb9Var, ysbVar);
        this.Y = kg1Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        gs0 gs0Var = this.X;
        if (gs0Var != null) {
            gl.r(gs0Var);
        }
        gs0 gs0Var2 = new gs0(this, (byte) 26);
        this.X = gs0Var2;
        gl.d3(gs0Var2);
    }

    @Override
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(kg1.S0, this.W, false);
        }
        gs0 gs0Var = this.X;
        if (gs0Var != null) {
            gl.r(gs0Var);
            this.X = null;
        }
        if (r11.a) {
            ae4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
