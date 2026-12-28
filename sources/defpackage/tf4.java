package defpackage;
public final class tf4 implements Runnable {
    public final byte a;
    public final yf4 b;

    public tf4(yf4 yf4Var, byte b) {
        this.a = b;
        this.b = yf4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yf4 yf4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = yf4Var.m;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = yf4Var.m;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
