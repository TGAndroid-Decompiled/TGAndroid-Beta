package defpackage;
public final class r87 extends cc2 {
    public int W;
    public Runnable X;
    public final v87 Y;

    public r87(v87 v87Var, eu euVar, vsb vsbVar) {
        super(null, euVar, vsbVar);
        this.Y = v87Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            gl.r(runnable);
        }
        q87 q87Var = new q87(this, (byte) 0);
        this.X = q87Var;
        gl.d3(q87Var);
        v87 v87Var = this.Y;
        if (v87Var.W) {
            v87Var.W = false;
            gl.d3(new q87(this, (byte) 1));
        }
    }

    @Override
    public final void V() {
        b97 b97Var = this.Y.d0;
        gl.r(b97Var.E);
        b97Var.E.run();
        if (this.W == -1) {
            this.W = kr7.f(b97Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            gl.r(runnable);
            this.X = null;
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            gl.r(runnable);
        }
        q87 q87Var = new q87(this, (byte) 2);
        this.X = q87Var;
        gl.d3(q87Var);
    }
}
