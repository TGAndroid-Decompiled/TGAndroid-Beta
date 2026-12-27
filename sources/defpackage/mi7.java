package defpackage;
public final class mi7 implements Runnable {
    public final byte a;
    public final ni7 b;

    public mi7(ni7 ni7Var, byte b) {
        this.a = b;
        this.b = ni7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ni7 ni7Var = this.b;
        switch (b) {
            case 0:
                if (ni7Var.W != -1) {
                    e38.f(ni7Var.Y.g0.x).j(ni7Var.W);
                    ni7Var.W = -1;
                    return;
                }
                return;
            case 1:
                ni7Var.Y.i();
                return;
            default:
                if (ni7Var.W != -1) {
                    e38.f(ni7Var.Y.g0.x).j(ni7Var.W);
                    ni7Var.W = -1;
                    return;
                }
                return;
        }
    }
}
