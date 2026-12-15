package defpackage;
public final class qq3 implements Runnable {
    public final byte a;
    public final zq3 b;

    public qq3(zq3 zq3Var, byte b) {
        this.a = b;
        this.b = zq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zq3 zq3Var = this.b;
        switch (b) {
            case 0:
                zq3Var.h = true;
                zq3Var.d(null);
                return;
            case 1:
                zq3Var.d(null);
                return;
            case 2:
                zq3Var.d(null);
                return;
            default:
                zq3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}
