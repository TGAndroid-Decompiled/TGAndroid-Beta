package defpackage;
public final class qy9 implements Runnable {
    public final byte a;
    public final ty9 b;

    public qy9(ty9 ty9Var, byte b) {
        this.a = b;
        this.b = ty9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ty9 ty9Var = this.b;
        switch (b) {
            case 0:
                if (ty9Var.W != 0) {
                    ty9Var.V = true;
                    return;
                }
                return;
            default:
                ty9Var.c();
                return;
        }
    }
}
