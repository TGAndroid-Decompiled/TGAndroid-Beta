package defpackage;
public final class go3 implements Runnable {
    public final byte a;
    public final po3 b;

    public go3(po3 po3Var, byte b) {
        this.a = b;
        this.b = po3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        po3 po3Var = this.b;
        switch (b) {
            case 0:
                po3Var.d(null);
                return;
            case 1:
                po3Var.g = true;
                po3Var.d(null);
                return;
            case 2:
                po3Var.d(null);
                return;
            default:
                po3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}
