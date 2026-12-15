package defpackage;
public final class tb7 extends cd2 {
    public int W;
    public Runnable X;
    public final xb7 Y;

    public tb7(xb7 xb7Var, cv cvVar, ayb aybVar) {
        super(null, cvVar, aybVar);
        this.Y = xb7Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            bm.r(runnable);
        }
        sb7 sb7Var = new sb7(this, (byte) 0);
        this.X = sb7Var;
        bm.f3(sb7Var);
        xb7 xb7Var = this.Y;
        if (xb7Var.W) {
            xb7Var.W = false;
            bm.f3(new sb7(this, (byte) 1));
        }
    }

    @Override
    public final void V() {
        dc7 dc7Var = this.Y.d0;
        bm.r(dc7Var.E);
        dc7Var.E.run();
        if (this.W == -1) {
            this.W = sv7.f(dc7Var.x).p(null, this.W, false);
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
        sb7 sb7Var = new sb7(this, (byte) 2);
        this.X = sb7Var;
        bm.f3(sb7Var);
    }
}
