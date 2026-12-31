package defpackage;
public final class qd4 implements Runnable {
    public final byte a;
    public final vd4 b;

    public qd4(vd4 vd4Var, byte b) {
        this.a = b;
        this.b = vd4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vd4 vd4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = vd4Var.m;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = vd4Var.m;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
