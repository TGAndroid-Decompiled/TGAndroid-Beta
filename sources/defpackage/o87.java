package defpackage;
public final class o87 implements Runnable {
    public final byte a;
    public final p87 b;

    public o87(p87 p87Var, byte b) {
        this.a = b;
        this.b = p87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p87 p87Var = this.b;
        switch (b) {
            case 0:
                if (p87Var.W != -1) {
                    ws7.f(p87Var.Y.g0.x).j(p87Var.W);
                    p87Var.W = -1;
                    return;
                }
                return;
            case 1:
                p87Var.Y.i();
                return;
            default:
                if (p87Var.W != -1) {
                    ws7.f(p87Var.Y.g0.x).j(p87Var.W);
                    p87Var.W = -1;
                    return;
                }
                return;
        }
    }
}
