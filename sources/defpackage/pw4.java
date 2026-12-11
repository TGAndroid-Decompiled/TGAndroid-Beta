package defpackage;
public final class pw4 implements Runnable {
    public final byte a;
    public final qw4 b;

    public pw4(qw4 qw4Var, byte b) {
        this.a = b;
        this.b = qw4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qw4 qw4Var = this.b;
        switch (b) {
            case 0:
                if (qw4Var.d.K == qw4Var) {
                    qw4Var.d.a0 = false;
                    qw4Var.d.b0 = null;
                    qw4Var.d.h();
                    return;
                }
                return;
            default:
                if (qw4Var.d.K == qw4Var && !qw4Var.b) {
                    qw4Var.d.a0 = true;
                    Runnable runnable = qw4Var.d.b0;
                    qw4Var.d.b0 = null;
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
