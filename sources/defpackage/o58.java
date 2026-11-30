package defpackage;
public final class o58 implements Runnable {
    public final byte a;
    public final z58 b;

    public o58(z58 z58Var, byte b) {
        this.a = b;
        this.b = z58Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z58 z58Var = this.b;
        switch (b) {
            case 0:
                if (z58Var.H) {
                    z58Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                z58Var.h();
                return;
            default:
                int i = z58.r0;
                z58Var.h();
                return;
        }
    }
}
