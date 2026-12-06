package defpackage;
public final class he4 implements Runnable {
    public final byte a;
    public final me4 b;

    public he4(me4 me4Var, byte b) {
        this.a = b;
        this.b = me4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        me4 me4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = me4Var.l;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = me4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
