package defpackage;
public final class p87 extends fc2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            hm.r(runnable);
            this.W = null;
        }
        o87 o87Var = new o87(this, (byte) 0);
        this.W = o87Var;
        hm.c3(o87Var);
    }

    @Override
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            hm.r(runnable);
            this.W = null;
        }
        if (f21.a) {
            fd4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            hm.r(runnable);
        }
        o87 o87Var = new o87(this, (byte) 1);
        this.W = o87Var;
        hm.c3(o87Var);
    }

    @Override
    public final void F() {
    }
}
