package defpackage;
public final class ad7 extends cd2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        zc7 zc7Var = new zc7(this, (byte) 0);
        this.W = zc7Var;
        bm.f3(zc7Var);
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
        zc7 zc7Var = new zc7(this, (byte) 1);
        this.W = zc7Var;
        bm.f3(zc7Var);
    }

    @Override
    public final void F() {
    }
}
