package defpackage;
public final class g28 implements Runnable {
    public final byte a;
    public final k28 b;

    public g28(k28 k28Var, byte b) {
        this.a = b;
        this.b = k28Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k28 k28Var = this.b;
        switch (b) {
            case 0:
                if (k28Var.g2) {
                    k28Var.g2 = false;
                    k28Var.Y1.setLoading(false);
                    k28Var.W0();
                    return;
                }
                return;
            case 1:
                if (!k28Var.e2) {
                    k28Var.e2 = true;
                    k28Var.d2 = false;
                    k28Var.c2 = false;
                    k28Var.dismiss();
                    Runnable runnable = k28Var.n2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!k28Var.f2) {
                    k28Var.f2 = true;
                    Runnable runnable2 = k28Var.p2;
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                k28Var.V0();
                return;
            default:
                k28Var.dismiss();
                return;
        }
    }
}
