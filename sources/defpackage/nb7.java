package defpackage;
public final class nb7 implements Runnable {
    public final byte a;
    public final ob7 b;

    public nb7(ob7 ob7Var, byte b) {
        this.a = b;
        this.b = ob7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ob7 ob7Var = this.b;
        switch (b) {
            case 0:
                if (ob7Var.W != -1) {
                    ov7.f(ob7Var.Y.d0.x).j(ob7Var.W);
                    ob7Var.W = -1;
                    return;
                }
                return;
            case 1:
                ob7Var.Y.i();
                return;
            default:
                if (ob7Var.W != -1) {
                    ov7.f(ob7Var.Y.d0.x).j(ob7Var.W);
                    ob7Var.W = -1;
                    return;
                }
                return;
        }
    }
}
