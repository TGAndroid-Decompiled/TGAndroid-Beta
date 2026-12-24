package defpackage;
public final class dk7 extends gf2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            cn.r(runnable);
            this.W = null;
        }
        ck7 ck7Var = new ck7(this, (byte) 0);
        this.W = ck7Var;
        cn.g3(ck7Var);
    }

    @Override
    public final void W() {
        Runnable runnable = this.W;
        if (runnable != null) {
            cn.r(runnable);
            this.W = null;
        }
        if (g41.a) {
            tk4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            cn.r(runnable);
        }
        ck7 ck7Var = new ck7(this, (byte) 1);
        this.W = ck7Var;
        cn.g3(ck7Var);
    }

    @Override
    public final void F() {
    }
}
