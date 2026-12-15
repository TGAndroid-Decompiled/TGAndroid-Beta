package defpackage;
public final class vb7 extends cd2 {
    public int W;
    public Runnable X;
    public final zb7 Y;

    public vb7(zb7 zb7Var, cv cvVar, cyb cybVar) {
        super(null, cvVar, cybVar);
        this.Y = zb7Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            bm.r(runnable);
        }
        ub7 ub7Var = new ub7(this, (byte) 0);
        this.X = ub7Var;
        bm.f3(ub7Var);
        zb7 zb7Var = this.Y;
        if (zb7Var.W) {
            zb7Var.W = false;
            bm.f3(new ub7(this, (byte) 1));
        }
    }

    @Override
    public final void V() {
        fc7 fc7Var = this.Y.d0;
        bm.r(fc7Var.E);
        fc7Var.E.run();
        if (this.W == -1) {
            this.W = uv7.f(fc7Var.x).p(null, this.W, false);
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
        ub7 ub7Var = new ub7(this, (byte) 2);
        this.X = ub7Var;
        bm.f3(ub7Var);
    }
}
