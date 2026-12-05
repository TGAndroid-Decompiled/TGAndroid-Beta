package defpackage;
public final class de4 implements Runnable {
    public final byte a;
    public final ie4 b;

    public de4(ie4 ie4Var, byte b) {
        this.a = b;
        this.b = ie4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ie4 ie4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = ie4Var.l;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = ie4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
