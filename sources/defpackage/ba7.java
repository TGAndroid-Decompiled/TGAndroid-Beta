package defpackage;
public final class ba7 implements Runnable {
    public final byte a;
    public final ca7 b;

    public ba7(ca7 ca7Var, byte b) {
        this.a = b;
        this.b = ca7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ca7 ca7Var = this.b;
        switch (b) {
            case 0:
                if (ca7Var.W != -1) {
                    yt7.f(ca7Var.Y.d0.x).j(ca7Var.W);
                    ca7Var.W = -1;
                    return;
                }
                return;
            case 1:
                ca7Var.Y.i();
                return;
            default:
                if (ca7Var.W != -1) {
                    yt7.f(ca7Var.Y.d0.x).j(ca7Var.W);
                    ca7Var.W = -1;
                    return;
                }
                return;
        }
    }
}
