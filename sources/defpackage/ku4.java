package defpackage;
public final class ku4 implements Runnable {
    public final byte a;
    public final qu4 b;

    public ku4(qu4 qu4Var, byte b) {
        this.a = b;
        this.b = qu4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qu4 qu4Var = this.b;
        switch (b) {
            case 0:
                qu4Var.t();
                if (qu4Var.b.g()) {
                    cn.h3(this, 500L);
                    return;
                }
                return;
            default:
                if (qu4Var.b.B()) {
                    cn.h3(this, 1500L);
                    return;
                }
                qu4Var.y = false;
                qu4Var.q(false);
                qu4Var.A = false;
                return;
        }
    }
}
