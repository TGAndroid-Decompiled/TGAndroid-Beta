package defpackage;
public final class oj7 extends ff2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            cn.r(runnable);
            this.W = null;
        }
        nj7 nj7Var = new nj7(this, (byte) 0);
        this.W = nj7Var;
        cn.g3(nj7Var);
    }

    @Override
    public final void W() {
        Runnable runnable = this.W;
        if (runnable != null) {
            cn.r(runnable);
            this.W = null;
        }
        if (e41.a) {
            rk4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            cn.r(runnable);
        }
        nj7 nj7Var = new nj7(this, (byte) 1);
        this.W = nj7Var;
        cn.g3(nj7Var);
    }

    @Override
    public final void F() {
    }
}
