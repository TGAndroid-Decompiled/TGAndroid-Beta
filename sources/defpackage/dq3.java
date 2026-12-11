package defpackage;
public final class dq3 implements Runnable {
    public final byte a;
    public final lq3 b;

    public dq3(lq3 lq3Var, byte b) {
        this.a = b;
        this.b = lq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lq3 lq3Var = this.b;
        switch (b) {
            case 0:
                lq3Var.h = true;
                lq3Var.d(null);
                return;
            case 1:
                lq3Var.d(null);
                return;
            case 2:
                lq3Var.d(null);
                return;
            default:
                lq3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}
