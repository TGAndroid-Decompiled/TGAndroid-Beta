package defpackage;
public final class iu4 implements Runnable {
    public final byte a;
    public final ju4 b;

    public iu4(ju4 ju4Var, byte b) {
        this.a = b;
        this.b = ju4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ju4 ju4Var = this.b;
        switch (b) {
            case 0:
                if (ju4Var.d.K == ju4Var) {
                    ju4Var.d.a0 = false;
                    ju4Var.d.b0 = null;
                    ju4Var.d.h();
                    return;
                }
                return;
            default:
                if (ju4Var.d.K == ju4Var && !ju4Var.b) {
                    ju4Var.d.a0 = true;
                    Runnable runnable = ju4Var.d.b0;
                    ju4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
