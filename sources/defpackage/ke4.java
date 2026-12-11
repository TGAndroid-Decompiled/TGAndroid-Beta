package defpackage;
public final class ke4 implements Runnable {
    public final byte a;
    public final pe4 b;

    public ke4(pe4 pe4Var, byte b) {
        this.a = b;
        this.b = pe4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pe4 pe4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = pe4Var.l;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = pe4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
