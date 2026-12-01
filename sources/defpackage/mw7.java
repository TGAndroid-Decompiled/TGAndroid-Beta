package defpackage;
public final class mw7 implements Runnable {
    public final byte a;
    public final qw7 b;

    public mw7(qw7 qw7Var, byte b) {
        this.a = b;
        this.b = qw7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qw7 qw7Var = this.b;
        switch (b) {
            case 0:
                if (qw7Var.g2) {
                    qw7Var.g2 = false;
                    qw7Var.Y1.setLoading(false);
                    qw7Var.V0();
                    return;
                }
                return;
            case 1:
                if (!qw7Var.e2) {
                    qw7Var.e2 = true;
                    qw7Var.d2 = false;
                    qw7Var.c2 = false;
                    qw7Var.dismiss();
                    Runnable runnable = qw7Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!qw7Var.f2) {
                    qw7Var.f2 = true;
                    j95 j95Var = qw7Var.o2;
                    if (j95Var != null) {
                        j95Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                qw7Var.U0();
                return;
            default:
                qw7Var.dismiss();
                return;
        }
    }
}
