package defpackage;
public final class iu3 implements Runnable {
    public final byte a;
    public final ru3 b;

    public iu3(ru3 ru3Var, byte b) {
        this.a = b;
        this.b = ru3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ru3 ru3Var = this.b;
        switch (b) {
            case 0:
                ru3Var.h = true;
                ru3Var.d(null);
                return;
            case 1:
                ru3Var.d(null);
                return;
            case 2:
                ru3Var.d(null);
                return;
            default:
                ru3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}
