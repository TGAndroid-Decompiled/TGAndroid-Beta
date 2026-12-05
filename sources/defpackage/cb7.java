package defpackage;
public final class cb7 extends pc2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            pl.r(runnable);
            this.W = null;
        }
        bb7 bb7Var = new bb7(this, (byte) 0);
        this.W = bb7Var;
        pl.e3(bb7Var);
    }

    @Override
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            pl.r(runnable);
            this.W = null;
        }
        if (e21.a) {
            ef4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            pl.r(runnable);
        }
        bb7 bb7Var = new bb7(this, (byte) 1);
        this.W = bb7Var;
        pl.e3(bb7Var);
    }

    @Override
    public final void F() {
    }
}
