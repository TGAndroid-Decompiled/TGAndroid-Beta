package defpackage;
public final class tj7 extends ye2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            an.r(runnable);
            this.W = null;
        }
        sj7 sj7Var = new sj7(this, (byte) 0);
        this.W = sj7Var;
        an.h3(sj7Var);
    }

    @Override
    public final void W() {
        Runnable runnable = this.W;
        if (runnable != null) {
            an.r(runnable);
            this.W = null;
        }
        if (a41.a) {
            mk4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            an.r(runnable);
        }
        sj7 sj7Var = new sj7(this, (byte) 1);
        this.W = sj7Var;
        an.h3(sj7Var);
    }

    @Override
    public final void F() {
    }
}
