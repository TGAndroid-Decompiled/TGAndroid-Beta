package defpackage;
public final class mu3 implements Runnable {
    public final byte a;
    public final vu3 b;

    public mu3(vu3 vu3Var, byte b) {
        this.a = b;
        this.b = vu3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vu3 vu3Var = this.b;
        switch (b) {
            case 0:
                vu3Var.h = true;
                vu3Var.d(null);
                return;
            case 1:
                vu3Var.d(null);
                return;
            case 2:
                vu3Var.d(null);
                return;
            default:
                vu3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}
