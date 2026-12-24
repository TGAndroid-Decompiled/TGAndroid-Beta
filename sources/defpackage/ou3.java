package defpackage;
public final class ou3 implements Runnable {
    public final byte a;
    public final xu3 b;

    public ou3(xu3 xu3Var, byte b) {
        this.a = b;
        this.b = xu3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xu3 xu3Var = this.b;
        switch (b) {
            case 0:
                xu3Var.h = true;
                xu3Var.d(null);
                return;
            case 1:
                xu3Var.d(null);
                return;
            case 2:
                xu3Var.d(null);
                return;
            default:
                xu3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}
