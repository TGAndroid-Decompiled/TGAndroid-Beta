package defpackage;
public final class tc7 extends rc2 {
    public int W;
    public Runnable X;
    public final wc7 Y;

    public tc7(wc7 wc7Var, ov ovVar, ule uleVar) {
        super(null, ovVar, uleVar);
        this.Y = wc7Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            nm.r(runnable);
        }
        sc7 sc7Var = new sc7(this, (byte) 0);
        this.X = sc7Var;
        nm.h3(sc7Var);
        wc7 wc7Var = this.Y;
        if (wc7Var.c0) {
            wc7Var.c0 = false;
            nm.h3(new sc7(this, (byte) 1));
        }
    }

    @Override
    public final void W() {
        cd7 cd7Var = this.Y.g0;
        nm.r(cd7Var.H);
        cd7Var.H.run();
        if (this.W == -1) {
            this.W = ex7.f(cd7Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            nm.r(runnable);
            this.X = null;
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            nm.r(runnable);
        }
        sc7 sc7Var = new sc7(this, (byte) 2);
        this.X = sc7Var;
        nm.h3(sc7Var);
    }
}
