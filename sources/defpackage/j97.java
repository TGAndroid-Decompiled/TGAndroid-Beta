package defpackage;
public final class j97 implements Runnable {
    public final byte a;
    public final k97 b;

    public j97(k97 k97Var, byte b) {
        this.a = b;
        this.b = k97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k97 k97Var = this.b;
        switch (b) {
            case 0:
                if (k97Var.W != -1) {
                    ds7.f(k97Var.Y.d0.x).j(k97Var.W);
                    k97Var.W = -1;
                    return;
                }
                return;
            case 1:
                k97Var.Y.i();
                return;
            default:
                if (k97Var.W != -1) {
                    ds7.f(k97Var.Y.d0.x).j(k97Var.W);
                    k97Var.W = -1;
                    return;
                }
                return;
        }
    }
}
