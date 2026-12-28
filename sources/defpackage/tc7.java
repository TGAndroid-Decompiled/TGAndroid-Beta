package defpackage;
public final class tc7 extends qc2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            nm.r(runnable);
            this.W = null;
        }
        sc7 sc7Var = new sc7(this, (byte) 0);
        this.W = sc7Var;
        nm.h3(sc7Var);
    }

    @Override
    public final void W() {
        Runnable runnable = this.W;
        if (runnable != null) {
            nm.r(runnable);
            this.W = null;
        }
        if (y21.a) {
            tg4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            nm.r(runnable);
        }
        sc7 sc7Var = new sc7(this, (byte) 1);
        this.W = sc7Var;
        nm.h3(sc7Var);
    }

    @Override
    public final void F() {
    }
}
