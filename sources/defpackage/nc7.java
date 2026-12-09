package defpackage;
public final class nc7 extends zc2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        mc7 mc7Var = new mc7(this, (byte) 0);
        this.W = mc7Var;
        bm.f3(mc7Var);
    }

    @Override
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        if (o21.a) {
            mf4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
        }
        mc7 mc7Var = new mc7(this, (byte) 1);
        this.W = mc7Var;
        bm.f3(mc7Var);
    }

    @Override
    public final void F() {
    }
}
