package defpackage;
public final class u97 extends jb2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            pm.r(runnable);
            this.W = null;
        }
        t97 t97Var = new t97(this, (byte) 0);
        this.W = t97Var;
        pm.h3(t97Var);
    }

    @Override
    public final void W() {
        Runnable runnable = this.W;
        if (runnable != null) {
            pm.r(runnable);
            this.W = null;
        }
        if (n21.a) {
            qe4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            pm.r(runnable);
        }
        t97 t97Var = new t97(this, (byte) 1);
        this.W = t97Var;
        pm.h3(t97Var);
    }

    @Override
    public final void F() {
    }
}
