package defpackage;
public final class ii7 extends ff2 {
    public int W;
    public Runnable X;
    public final mi7 Y;

    public ii7(mi7 mi7Var, ew ewVar, z6c z6cVar) {
        super(null, ewVar, z6cVar);
        this.Y = mi7Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            cn.r(runnable);
        }
        hi7 hi7Var = new hi7(this, (byte) 0);
        this.X = hi7Var;
        cn.g3(hi7Var);
        mi7 mi7Var = this.Y;
        if (mi7Var.c0) {
            mi7Var.c0 = false;
            cn.g3(new hi7(this, (byte) 1));
        }
    }

    @Override
    public final void W() {
        si7 si7Var = this.Y.g0;
        cn.r(si7Var.H);
        si7Var.H.run();
        if (this.W == -1) {
            this.W = v28.f(si7Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            cn.r(runnable);
            this.X = null;
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            cn.r(runnable);
        }
        hi7 hi7Var = new hi7(this, (byte) 2);
        this.X = hi7Var;
        cn.g3(hi7Var);
    }
}
