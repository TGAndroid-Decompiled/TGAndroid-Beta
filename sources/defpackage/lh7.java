package defpackage;
public final class lh7 extends fe2 {
    public int W;
    public Runnable X;
    public final ph7 Y;

    public lh7(ph7 ph7Var, ev evVar, f6c f6cVar) {
        super(null, evVar, f6cVar);
        this.Y = ph7Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            cm.r(runnable);
        }
        kh7 kh7Var = new kh7(this, (byte) 0);
        this.X = kh7Var;
        cm.f3(kh7Var);
        ph7 ph7Var = this.Y;
        if (ph7Var.c0) {
            ph7Var.c0 = false;
            cm.f3(new kh7(this, (byte) 1));
        }
    }

    @Override
    public final void V() {
        vh7 vh7Var = this.Y.g0;
        cm.r(vh7Var.H);
        vh7Var.H.run();
        if (this.W == -1) {
            this.W = v18.f(vh7Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            cm.r(runnable);
            this.X = null;
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            cm.r(runnable);
        }
        kh7 kh7Var = new kh7(this, (byte) 2);
        this.X = kh7Var;
        cm.f3(kh7Var);
    }
}
