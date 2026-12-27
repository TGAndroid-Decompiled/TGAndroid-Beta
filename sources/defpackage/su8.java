package defpackage;
public final class su8 implements Runnable {
    public final byte a;
    public final uu8 b;

    public su8(uu8 uu8Var, byte b) {
        this.a = b;
        this.b = uu8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uu8 uu8Var = this.b;
        switch (b) {
            case 0:
                uu8Var.d.a(false);
                return;
            default:
                Runnable runnable = uu8Var.L;
                uu8Var.L = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = uu8Var.M;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
