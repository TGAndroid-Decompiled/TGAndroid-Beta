package defpackage;
public final class vi7 implements Runnable {
    public final byte a;
    public final wi7 b;

    public vi7(wi7 wi7Var, byte b) {
        this.a = b;
        this.b = wi7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wi7 wi7Var = this.b;
        switch (b) {
            case 0:
                if (wi7Var.W != -1) {
                    j38.f(wi7Var.Y.g0.x).j(wi7Var.W);
                    wi7Var.W = -1;
                    return;
                }
                return;
            case 1:
                wi7Var.Y.i();
                return;
            default:
                if (wi7Var.W != -1) {
                    j38.f(wi7Var.Y.g0.x).j(wi7Var.W);
                    wi7Var.W = -1;
                    return;
                }
                return;
        }
    }
}
