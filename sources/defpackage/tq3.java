package defpackage;
public final class tq3 implements Runnable {
    public final byte a;
    public final cr3 b;

    public tq3(cr3 cr3Var, byte b) {
        this.a = b;
        this.b = cr3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cr3 cr3Var = this.b;
        switch (b) {
            case 0:
                cr3Var.h = true;
                cr3Var.d(null);
                return;
            case 1:
                cr3Var.d(null);
                return;
            case 2:
                cr3Var.d(null);
                return;
            default:
                cr3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}
