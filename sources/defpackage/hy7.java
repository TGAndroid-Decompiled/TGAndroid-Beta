package defpackage;
public final class hy7 implements Runnable {
    public final byte a;
    public final ly7 b;

    public hy7(ly7 ly7Var, byte b) {
        this.a = b;
        this.b = ly7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ly7 ly7Var = this.b;
        switch (b) {
            case 0:
                if (ly7Var.j2) {
                    ly7Var.j2 = false;
                    ly7Var.b2.setLoading(false);
                    ly7Var.W0();
                    return;
                }
                return;
            case 1:
                if (!ly7Var.h2) {
                    ly7Var.h2 = true;
                    ly7Var.g2 = false;
                    ly7Var.f2 = false;
                    ly7Var.dismiss();
                    Runnable runnable = ly7Var.q2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!ly7Var.i2) {
                    ly7Var.i2 = true;
                    Runnable runnable2 = ly7Var.s2;
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ly7Var.V0();
                return;
            default:
                ly7Var.dismiss();
                return;
        }
    }
}
