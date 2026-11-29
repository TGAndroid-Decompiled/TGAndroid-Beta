package defpackage;
public final class ap3 implements Runnable {
    public final byte a;
    public final jp3 b;

    public ap3(jp3 jp3Var, byte b) {
        this.a = b;
        this.b = jp3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jp3 jp3Var = this.b;
        switch (b) {
            case 0:
                jp3Var.d(null);
                return;
            case 1:
                jp3Var.g = true;
                jp3Var.d(null);
                return;
            case 2:
                jp3Var.d(null);
                return;
            default:
                jp3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}
