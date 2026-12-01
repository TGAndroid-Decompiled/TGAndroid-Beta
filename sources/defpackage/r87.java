package defpackage;
public final class r87 implements Runnable {
    public final byte a;
    public final s87 b;

    public r87(s87 s87Var, byte b) {
        this.a = b;
        this.b = s87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s87 s87Var = this.b;
        switch (b) {
            case 0:
                if (s87Var.W != -1) {
                    nr7.f(s87Var.Y.d0.x).j(s87Var.W);
                    s87Var.W = -1;
                    return;
                }
                return;
            case 1:
                s87Var.Y.i();
                return;
            default:
                if (s87Var.W != -1) {
                    nr7.f(s87Var.Y.d0.x).j(s87Var.W);
                    s87Var.W = -1;
                    return;
                }
                return;
        }
    }
}
