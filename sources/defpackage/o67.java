package defpackage;
public final class o67 implements Runnable {
    public final byte a;
    public final p67 b;

    public o67(p67 p67Var, byte b) {
        this.a = b;
        this.b = p67Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p67 p67Var = this.b;
        switch (b) {
            case 0:
                if (p67Var.W != -1) {
                    ep7.f(p67Var.Y.d0.x).j(p67Var.W);
                    p67Var.W = -1;
                    return;
                }
                return;
            case 1:
                p67Var.Y.i();
                return;
            default:
                if (p67Var.W != -1) {
                    ep7.f(p67Var.Y.d0.x).j(p67Var.W);
                    p67Var.W = -1;
                    return;
                }
                return;
        }
    }
}
