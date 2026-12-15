package defpackage;
public final class ew6 implements Runnable {
    public final byte a;
    public final py6 b;
    public final boolean c;
    public final int d;

    public ew6(py6 py6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = py6Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        py6 py6Var = this.b;
        switch (b) {
            case 0:
                py6Var.r0[z ? 1 : 0] = i;
                return;
            default:
                py6Var.x0[z ? 1 : 0] = false;
                py6Var.y0[z ? 1 : 0] = true;
                py6Var.r0[z ? 1 : 0] = i;
                return;
        }
    }
}
