package defpackage;
public final class v77 extends ib2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
            this.W = null;
        }
        u77 u77Var = new u77(this, (byte) 0);
        this.W = u77Var;
        gl.d3(u77Var);
    }

    @Override
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
            this.W = null;
        }
        if (g11.a) {
            yc4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
        }
        u77 u77Var = new u77(this, (byte) 1);
        this.W = u77Var;
        gl.d3(u77Var);
    }

    @Override
    public final void F() {
    }
}
