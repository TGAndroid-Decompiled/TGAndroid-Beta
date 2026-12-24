package defpackage;
public final class mx4 implements Runnable {
    public final byte a;
    public final nx4 b;

    public mx4(nx4 nx4Var, byte b) {
        this.a = b;
        this.b = nx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nx4 nx4Var = this.b;
        switch (b) {
            case 0:
                if (nx4Var.d.K == nx4Var) {
                    nx4Var.d.a0 = false;
                    nx4Var.d.b0 = null;
                    nx4Var.d.h();
                    return;
                }
                return;
            default:
                if (nx4Var.d.K == nx4Var && !nx4Var.b) {
                    nx4Var.d.a0 = true;
                    Runnable runnable = nx4Var.d.b0;
                    nx4Var.d.b0 = null;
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
