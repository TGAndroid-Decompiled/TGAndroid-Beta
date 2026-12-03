package defpackage;
public final class p88 implements Runnable {
    public final byte a;
    public final a98 b;

    public p88(a98 a98Var, byte b) {
        this.a = b;
        this.b = a98Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a98 a98Var = this.b;
        switch (b) {
            case 0:
                if (a98Var.H) {
                    a98Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                a98Var.h();
                return;
            default:
                int i = a98.r0;
                a98Var.h();
                return;
        }
    }
}
