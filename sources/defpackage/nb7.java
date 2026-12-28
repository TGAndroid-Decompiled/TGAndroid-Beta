package defpackage;
public final class nb7 extends qc2 {
    public int W;
    public Runnable X;
    public final qb7 Y;

    public nb7(qb7 qb7Var, ov ovVar, wie wieVar) {
        super(null, ovVar, wieVar);
        this.Y = qb7Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            nm.r(runnable);
        }
        mb7 mb7Var = new mb7(this, (byte) 0);
        this.X = mb7Var;
        nm.h3(mb7Var);
        qb7 qb7Var = this.Y;
        if (qb7Var.c0) {
            qb7Var.c0 = false;
            nm.h3(new mb7(this, (byte) 1));
        }
    }

    @Override
    public final void W() {
        wb7 wb7Var = this.Y.g0;
        nm.r(wb7Var.H);
        wb7Var.H.run();
        if (this.W == -1) {
            this.W = yv7.f(wb7Var.x).p(null, this.W, false);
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
        mb7 mb7Var = new mb7(this, (byte) 2);
        this.X = mb7Var;
        nm.h3(mb7Var);
    }
}
