package defpackage;
public final class ht3 implements Runnable {
    public final byte a;
    public final qt3 b;

    public ht3(qt3 qt3Var, byte b) {
        this.a = b;
        this.b = qt3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qt3 qt3Var = this.b;
        switch (b) {
            case 0:
                qt3Var.h = true;
                qt3Var.d(null);
                return;
            case 1:
                qt3Var.d(null);
                return;
            case 2:
                qt3Var.d(null);
                return;
            default:
                qt3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}
