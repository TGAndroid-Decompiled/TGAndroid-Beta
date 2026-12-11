package defpackage;
public final class bc7 extends xc2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            am.r(runnable);
            this.W = null;
        }
        ac7 ac7Var = new ac7(this, (byte) 0);
        this.W = ac7Var;
        am.f3(ac7Var);
    }

    @Override
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            am.r(runnable);
            this.W = null;
        }
        if (o21.a) {
            lf4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            am.r(runnable);
        }
        ac7 ac7Var = new ac7(this, (byte) 1);
        this.W = ac7Var;
        am.f3(ac7Var);
    }

    @Override
    public final void F() {
    }
}
