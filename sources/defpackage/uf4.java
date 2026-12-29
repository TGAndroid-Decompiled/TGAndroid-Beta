package defpackage;
public final class uf4 implements Runnable {
    public final byte a;
    public final zf4 b;

    public uf4(zf4 zf4Var, byte b) {
        this.a = b;
        this.b = zf4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zf4 zf4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = zf4Var.m;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = zf4Var.m;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
