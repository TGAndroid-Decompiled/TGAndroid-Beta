package defpackage;
public final class ra7 extends pc2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            ol.r(runnable);
            this.W = null;
        }
        qa7 qa7Var = new qa7(this, (byte) 0);
        this.W = qa7Var;
        ol.d3(qa7Var);
    }

    @Override
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            ol.r(runnable);
            this.W = null;
        }
        if (d21.a) {
            ve4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            ol.r(runnable);
        }
        qa7 qa7Var = new qa7(this, (byte) 1);
        this.W = qa7Var;
        ol.d3(qa7Var);
    }

    @Override
    public final void F() {
    }
}
