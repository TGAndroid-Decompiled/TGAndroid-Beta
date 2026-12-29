package defpackage;
public final class dh1 extends rc2 {
    public int W;
    public nt0 X;
    public final kh1 Y;

    public dh1(kh1 kh1Var, ch9 ch9Var, ule uleVar) {
        super(null, ch9Var, uleVar);
        this.Y = kh1Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        nt0 nt0Var = this.X;
        if (nt0Var != null) {
            nm.r(nt0Var);
        }
        nt0 nt0Var2 = new nt0(this, (byte) 27);
        this.X = nt0Var2;
        nm.h3(nt0Var2);
    }

    @Override
    public final void W() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(kh1.V0, this.W, false);
        }
        nt0 nt0Var = this.X;
        if (nt0Var != null) {
            nm.r(nt0Var);
            this.X = null;
        }
        if (z21.a) {
            ug4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
