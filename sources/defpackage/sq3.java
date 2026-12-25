package defpackage;
public final class sq3 implements Runnable {
    public final byte a;
    public final wq3 b;

    public sq3(wq3 wq3Var, byte b) {
        this.a = b;
        this.b = wq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wq3 wq3Var = this.b;
        switch (b) {
            case 0:
                wq3Var.X(false);
                return;
            default:
                wq3Var.O(true);
                return;
        }
    }
}
