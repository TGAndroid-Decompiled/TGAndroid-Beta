package defpackage;
public final class ec4 implements Runnable {
    public final byte a;
    public final jc4 b;

    public ec4(jc4 jc4Var, byte b) {
        this.a = b;
        this.b = jc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jc4 jc4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = jc4Var.l;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = jc4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
