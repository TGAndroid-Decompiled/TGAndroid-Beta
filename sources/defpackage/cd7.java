package defpackage;
public final class cd7 extends cd2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        bd7 bd7Var = new bd7(this, (byte) 0);
        this.W = bd7Var;
        bm.f3(bd7Var);
    }

    @Override
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        if (o21.a) {
            cg4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
        }
        bd7 bd7Var = new bd7(this, (byte) 1);
        this.W = bd7Var;
        bm.f3(bd7Var);
    }

    @Override
    public final void F() {
    }
}
