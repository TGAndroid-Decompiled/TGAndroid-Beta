package defpackage;
public final class vp3 implements Runnable {
    public final byte a;
    public final dq3 b;

    public vp3(dq3 dq3Var, byte b) {
        this.a = b;
        this.b = dq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dq3 dq3Var = this.b;
        switch (b) {
            case 0:
                dq3Var.g = true;
                dq3Var.d(null);
                return;
            case 1:
                dq3Var.d(null);
                return;
            case 2:
                dq3Var.d(null);
                return;
            default:
                dq3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}
