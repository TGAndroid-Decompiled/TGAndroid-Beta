package defpackage;
public final class on3 implements Runnable {
    public final byte a;
    public final sn3 b;

    public on3(sn3 sn3Var, byte b) {
        this.a = b;
        this.b = sn3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sn3 sn3Var = this.b;
        switch (b) {
            case 0:
                sn3Var.X(false);
                return;
            default:
                sn3Var.O(true);
                return;
        }
    }
}
