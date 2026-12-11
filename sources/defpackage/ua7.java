package defpackage;
public final class ua7 extends xc2 {
    public int W;
    public Runnable X;
    public final ya7 Y;

    public ua7(ya7 ya7Var, bv bvVar, ewb ewbVar) {
        super(null, bvVar, ewbVar);
        this.Y = ya7Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            am.r(runnable);
        }
        ta7 ta7Var = new ta7(this, (byte) 0);
        this.X = ta7Var;
        am.f3(ta7Var);
        ya7 ya7Var = this.Y;
        if (ya7Var.W) {
            ya7Var.W = false;
            am.f3(new ta7(this, (byte) 1));
        }
    }

    @Override
    public final void V() {
        eb7 eb7Var = this.Y.d0;
        am.r(eb7Var.E);
        eb7Var.E.run();
        if (this.W == -1) {
            this.W = ru7.f(eb7Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            am.r(runnable);
            this.X = null;
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            am.r(runnable);
        }
        ta7 ta7Var = new ta7(this, (byte) 2);
        this.X = ta7Var;
        am.f3(ta7Var);
    }
}
