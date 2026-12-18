package defpackage;
public final class kt8 implements Runnable {
    public final byte a;
    public final mt8 b;

    public kt8(mt8 mt8Var, byte b) {
        this.a = b;
        this.b = mt8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mt8 mt8Var = this.b;
        switch (b) {
            case 0:
                mt8Var.d.a(false);
                return;
            default:
                Runnable runnable = mt8Var.L;
                mt8Var.L = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = mt8Var.M;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
