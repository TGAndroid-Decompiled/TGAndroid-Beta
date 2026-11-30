package defpackage;
public final class p67 extends ib2 {
    public int W;
    public Runnable X;
    public final t67 Y;

    public p67(t67 t67Var, fu fuVar, kqb kqbVar) {
        super(null, fuVar, kqbVar);
        this.Y = t67Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            gl.r(runnable);
        }
        o67 o67Var = new o67(this, (byte) 0);
        this.X = o67Var;
        gl.d3(o67Var);
        t67 t67Var = this.Y;
        if (t67Var.W) {
            t67Var.W = false;
            gl.d3(new o67(this, (byte) 1));
        }
    }

    @Override
    public final void V() {
        z67 z67Var = this.Y.d0;
        gl.r(z67Var.E);
        z67Var.E.run();
        if (this.W == -1) {
            this.W = ep7.f(z67Var.x).p(null, this.W, false);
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
        o67 o67Var = new o67(this, (byte) 2);
        this.X = o67Var;
        gl.d3(o67Var);
    }
}
