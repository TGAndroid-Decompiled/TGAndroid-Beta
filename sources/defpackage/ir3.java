package defpackage;
public final class ir3 implements Runnable {
    public final byte a;
    public final rr3 b;

    public ir3(rr3 rr3Var, byte b) {
        this.a = b;
        this.b = rr3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rr3 rr3Var = this.b;
        switch (b) {
            case 0:
                rr3Var.h = true;
                rr3Var.d(null);
                return;
            case 1:
                rr3Var.d(null);
                return;
            case 2:
                rr3Var.d(null);
                return;
            default:
                rr3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}
