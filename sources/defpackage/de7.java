package defpackage;
public final class de7 extends bd2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        ce7 ce7Var = new ce7(this, (byte) 0);
        this.W = ce7Var;
        bm.g3(ce7Var);
    }

    @Override
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        if (l21.a) {
            zf4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
        }
        ce7 ce7Var = new ce7(this, (byte) 1);
        this.W = ce7Var;
        bm.g3(ce7Var);
    }

    @Override
    public final void F() {
    }
}
