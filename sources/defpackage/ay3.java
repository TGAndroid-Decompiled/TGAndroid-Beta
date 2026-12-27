package defpackage;
public final class ay3 implements Runnable {
    public final byte a;
    public final cy3 b;
    public final dy3 c;

    public ay3(cy3 cy3Var, dy3 dy3Var, byte b) {
        this.a = b;
        this.b = cy3Var;
        this.c = dy3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dy3 dy3Var = this.c;
        cy3 cy3Var = this.b;
        switch (b) {
            case 0:
                dy3Var.J(cy3Var.a, cy3Var.b);
                return;
            default:
                dy3Var.z(cy3Var.a, cy3Var.b);
                return;
        }
    }
}
