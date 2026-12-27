package defpackage;
public final class ni7 extends ye2 {
    public int W;
    public Runnable X;
    public final ri7 Y;

    public ni7(ri7 ri7Var, cw cwVar, krd krdVar) {
        super(null, cwVar, krdVar);
        this.Y = ri7Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            an.r(runnable);
        }
        mi7 mi7Var = new mi7(this, (byte) 0);
        this.X = mi7Var;
        an.h3(mi7Var);
        ri7 ri7Var = this.Y;
        if (ri7Var.c0) {
            ri7Var.c0 = false;
            an.h3(new mi7(this, (byte) 1));
        }
    }

    @Override
    public final void W() {
        xi7 xi7Var = this.Y.g0;
        an.r(xi7Var.H);
        xi7Var.H.run();
        if (this.W == -1) {
            this.W = e38.f(xi7Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            an.r(runnable);
            this.X = null;
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            an.r(runnable);
        }
        mi7 mi7Var = new mi7(this, (byte) 2);
        this.X = mi7Var;
        an.h3(mi7Var);
    }
}
