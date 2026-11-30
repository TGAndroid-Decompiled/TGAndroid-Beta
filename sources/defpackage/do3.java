package defpackage;
public final class do3 implements Runnable {
    public final byte a;
    public final mo3 b;

    public do3(mo3 mo3Var, byte b) {
        this.a = b;
        this.b = mo3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mo3 mo3Var = this.b;
        switch (b) {
            case 0:
                mo3Var.d(null);
                return;
            case 1:
                mo3Var.g = true;
                mo3Var.d(null);
                return;
            case 2:
                mo3Var.d(null);
                return;
            default:
                mo3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}
