package defpackage;
public final class dc4 implements Runnable {
    public final byte a;
    public final ic4 b;

    public dc4(ic4 ic4Var, byte b) {
        this.a = b;
        this.b = ic4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ic4 ic4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = ic4Var.l;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = ic4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
