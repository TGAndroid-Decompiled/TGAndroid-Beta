package defpackage;
public final class r77 extends jb2 {
    public int W;
    public Runnable X;
    public final v77 Y;

    public r77(v77 v77Var, fu fuVar, trb trbVar) {
        super(null, fuVar, trbVar);
        this.Y = v77Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            hl.r(runnable);
        }
        q77 q77Var = new q77(this, (byte) 0);
        this.X = q77Var;
        hl.d3(q77Var);
        v77 v77Var = this.Y;
        if (v77Var.W) {
            v77Var.W = false;
            hl.d3(new q77(this, (byte) 1));
        }
    }

    @Override
    public final void V() {
        b87 b87Var = this.Y.d0;
        hl.r(b87Var.E);
        b87Var.E.run();
        if (this.W == -1) {
            this.W = lq7.f(b87Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            hl.r(runnable);
            this.X = null;
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            hl.r(runnable);
        }
        q77 q77Var = new q77(this, (byte) 2);
        this.X = q77Var;
        hl.d3(q77Var);
    }
}
