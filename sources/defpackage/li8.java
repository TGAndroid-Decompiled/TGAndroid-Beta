package defpackage;
public final class li8 implements Runnable {
    public final byte a;
    public final ni8 b;

    public li8(ni8 ni8Var, byte b) {
        this.a = b;
        this.b = ni8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ni8 ni8Var = this.b;
        switch (b) {
            case 0:
                ni8Var.d.a(false);
                return;
            default:
                Runnable runnable = ni8Var.I;
                ni8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = ni8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
