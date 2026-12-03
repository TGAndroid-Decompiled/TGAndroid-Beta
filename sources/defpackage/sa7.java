package defpackage;
public final class sa7 extends qc2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            pl.r(runnable);
            this.W = null;
        }
        ra7 ra7Var = new ra7(this, (byte) 0);
        this.W = ra7Var;
        pl.e3(ra7Var);
    }

    @Override
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            pl.r(runnable);
            this.W = null;
        }
        if (e21.a) {
            ve4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            pl.r(runnable);
        }
        ra7 ra7Var = new ra7(this, (byte) 1);
        this.W = ra7Var;
        pl.e3(ra7Var);
    }

    @Override
    public final void F() {
    }
}
