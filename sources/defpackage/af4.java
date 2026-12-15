package defpackage;
public final class af4 implements Runnable {
    public final byte a;
    public final ff4 b;

    public af4(ff4 ff4Var, byte b) {
        this.a = b;
        this.b = ff4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ff4 ff4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = ff4Var.l;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = ff4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
