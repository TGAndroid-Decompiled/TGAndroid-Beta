package defpackage;
public final class qa7 extends pc2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            ol.r(runnable);
            this.W = null;
        }
        pa7 pa7Var = new pa7(this, (byte) 0);
        this.W = pa7Var;
        ol.d3(pa7Var);
    }

    @Override
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            ol.r(runnable);
            this.W = null;
        }
        if (d21.a) {
            ue4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            ol.r(runnable);
        }
        pa7 pa7Var = new pa7(this, (byte) 1);
        this.W = pa7Var;
        ol.d3(pa7Var);
    }

    @Override
    public final void F() {
    }
}
