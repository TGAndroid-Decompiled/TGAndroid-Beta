package defpackage;
public final class ey3 implements Runnable {
    public final byte a;
    public final gy3 b;
    public final hy3 c;

    public ey3(gy3 gy3Var, hy3 hy3Var, byte b) {
        this.a = b;
        this.b = gy3Var;
        this.c = hy3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hy3 hy3Var = this.c;
        gy3 gy3Var = this.b;
        switch (b) {
            case 0:
                hy3Var.J(gy3Var.a, gy3Var.b);
                return;
            default:
                hy3Var.z(gy3Var.a, gy3Var.b);
                return;
        }
    }
}
