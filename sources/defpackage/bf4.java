package defpackage;
public final class bf4 implements Runnable {
    public final byte a;
    public final gf4 b;

    public bf4(gf4 gf4Var, byte b) {
        this.a = b;
        this.b = gf4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gf4 gf4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = gf4Var.l;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = gf4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
