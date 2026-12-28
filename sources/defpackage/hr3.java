package defpackage;
public final class hr3 implements Runnable {
    public final byte a;
    public final qr3 b;

    public hr3(qr3 qr3Var, byte b) {
        this.a = b;
        this.b = qr3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qr3 qr3Var = this.b;
        switch (b) {
            case 0:
                qr3Var.h = true;
                qr3Var.d(null);
                return;
            case 1:
                qr3Var.d(null);
                return;
            case 2:
                qr3Var.d(null);
                return;
            default:
                qr3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}
