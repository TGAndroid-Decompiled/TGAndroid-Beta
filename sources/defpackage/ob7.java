package defpackage;
public final class ob7 extends cd2 {
    public int W;
    public Runnable X;
    public final sb7 Y;

    public ob7(sb7 sb7Var, cv cvVar, rxb rxbVar) {
        super(null, cvVar, rxbVar);
        this.Y = sb7Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            bm.r(runnable);
        }
        nb7 nb7Var = new nb7(this, (byte) 0);
        this.X = nb7Var;
        bm.f3(nb7Var);
        sb7 sb7Var = this.Y;
        if (sb7Var.W) {
            sb7Var.W = false;
            bm.f3(new nb7(this, (byte) 1));
        }
    }

    @Override
    public final void V() {
        yb7 yb7Var = this.Y.d0;
        bm.r(yb7Var.E);
        yb7Var.E.run();
        if (this.W == -1) {
            this.W = ov7.f(yb7Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            bm.r(runnable);
            this.X = null;
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            bm.r(runnable);
        }
        nb7 nb7Var = new nb7(this, (byte) 2);
        this.X = nb7Var;
        bm.f3(nb7Var);
    }
}
