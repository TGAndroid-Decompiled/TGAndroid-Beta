package defpackage;
public final class k97 implements Runnable {
    public final byte a;
    public final l97 b;

    public k97(l97 l97Var, byte b) {
        this.a = b;
        this.b = l97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l97 l97Var = this.b;
        switch (b) {
            case 0:
                if (l97Var.W != -1) {
                    es7.f(l97Var.Y.d0.x).j(l97Var.W);
                    l97Var.W = -1;
                    return;
                }
                return;
            case 1:
                l97Var.Y.i();
                return;
            default:
                if (l97Var.W != -1) {
                    es7.f(l97Var.Y.d0.x).j(l97Var.W);
                    l97Var.W = -1;
                    return;
                }
                return;
        }
    }
}
