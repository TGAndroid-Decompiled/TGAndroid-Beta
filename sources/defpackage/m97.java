package defpackage;
public final class m97 extends qc2 {
    public int W;
    public Runnable X;
    public final q97 Y;

    public m97(q97 q97Var, su suVar, stb stbVar) {
        super(null, suVar, stbVar);
        this.Y = q97Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            pl.r(runnable);
        }
        l97 l97Var = new l97(this, (byte) 0);
        this.X = l97Var;
        pl.e3(l97Var);
        q97 q97Var = this.Y;
        if (q97Var.W) {
            q97Var.W = false;
            pl.e3(new l97(this, (byte) 1));
        }
    }

    @Override
    public final void V() {
        w97 w97Var = this.Y.d0;
        pl.r(w97Var.E);
        w97Var.E.run();
        if (this.W == -1) {
            this.W = es7.f(w97Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            pl.r(runnable);
            this.X = null;
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            pl.r(runnable);
        }
        l97 l97Var = new l97(this, (byte) 2);
        this.X = l97Var;
        pl.e3(l97Var);
    }
}
