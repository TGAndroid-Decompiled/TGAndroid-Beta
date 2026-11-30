package defpackage;
public final class rk3 implements Runnable {
    public final byte a;
    public final wk3 b;

    public rk3(wk3 wk3Var, byte b) {
        this.a = b;
        this.b = wk3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wk3 wk3Var = this.b;
        switch (b) {
            case 0:
                wk3Var.X(false);
                return;
            default:
                wk3Var.O(true);
                return;
        }
    }
}
