package defpackage;
public final class o88 implements Runnable {
    public final byte a;
    public final z88 b;

    public o88(z88 z88Var, byte b) {
        this.a = b;
        this.b = z88Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z88 z88Var = this.b;
        switch (b) {
            case 0:
                if (z88Var.H) {
                    z88Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                z88Var.h();
                return;
            default:
                int i = z88.r0;
                z88Var.h();
                return;
        }
    }
}
