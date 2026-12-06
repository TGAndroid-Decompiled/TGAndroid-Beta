package defpackage;
public final class ib7 extends uc2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            ul.r(runnable);
            this.W = null;
        }
        hb7 hb7Var = new hb7(this, (byte) 0);
        this.W = hb7Var;
        ul.e3(hb7Var);
    }

    @Override
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            ul.r(runnable);
            this.W = null;
        }
        if (j21.a) {
            if4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            ul.r(runnable);
        }
        hb7 hb7Var = new hb7(this, (byte) 1);
        this.W = hb7Var;
        ul.e3(hb7Var);
    }

    @Override
    public final void F() {
    }
}
