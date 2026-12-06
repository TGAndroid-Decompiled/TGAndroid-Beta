package defpackage;
public final class km3 implements Runnable {
    public final byte a;
    public final pm3 b;

    public km3(pm3 pm3Var, byte b) {
        this.a = b;
        this.b = pm3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pm3 pm3Var = this.b;
        switch (b) {
            case 0:
                pm3Var.X(false);
                return;
            default:
                pm3Var.O(true);
                return;
        }
    }
}
