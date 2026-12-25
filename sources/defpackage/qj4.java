package defpackage;
public final class qj4 implements Runnable {
    public final byte a;
    public final vj4 b;

    public qj4(vj4 vj4Var, byte b) {
        this.a = b;
        this.b = vj4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vj4 vj4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = vj4Var.l;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = vj4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
