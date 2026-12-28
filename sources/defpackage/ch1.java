package defpackage;
public final class ch1 extends qc2 {
    public int W;
    public nt0 X;
    public final jh1 Y;

    public ch1(jh1 jh1Var, kf9 kf9Var, wie wieVar) {
        super(null, kf9Var, wieVar);
        this.Y = jh1Var;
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
            this.W = this.Y.getNotificationCenter().p(jh1.V0, this.W, false);
        }
        nt0 nt0Var = this.X;
        if (nt0Var != null) {
            nm.r(nt0Var);
            this.X = null;
        }
        if (y21.a) {
            tg4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
