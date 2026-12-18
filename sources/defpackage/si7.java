package defpackage;
public final class si7 extends fe2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            cm.r(runnable);
            this.W = null;
        }
        ri7 ri7Var = new ri7(this, (byte) 0);
        this.W = ri7Var;
        cm.f3(ri7Var);
    }

    @Override
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            cm.r(runnable);
            this.W = null;
        }
        if (g31.a) {
            pj4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            cm.r(runnable);
        }
        ri7 ri7Var = new ri7(this, (byte) 1);
        this.W = ri7Var;
        cm.f3(ri7Var);
    }

    @Override
    public final void F() {
    }
}
