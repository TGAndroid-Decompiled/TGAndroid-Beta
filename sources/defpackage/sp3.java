package defpackage;
public final class sp3 implements Runnable {
    public final byte a;
    public final bq3 b;

    public sp3(bq3 bq3Var, byte b) {
        this.a = b;
        this.b = bq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bq3 bq3Var = this.b;
        switch (b) {
            case 0:
                bq3Var.h = true;
                bq3Var.d(null);
                return;
            case 1:
                bq3Var.d(null);
                return;
            case 2:
                bq3Var.d(null);
                return;
            default:
                bq3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}
