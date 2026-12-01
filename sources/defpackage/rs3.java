package defpackage;
public final class rs3 implements Runnable {
    public final byte a;
    public final ts3 b;
    public final us3 c;

    public rs3(ts3 ts3Var, us3 us3Var, byte b) {
        this.a = b;
        this.b = ts3Var;
        this.c = us3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        us3 us3Var = this.c;
        ts3 ts3Var = this.b;
        switch (b) {
            case 0:
                us3Var.I(ts3Var.a, ts3Var.b);
                return;
            default:
                us3Var.y(ts3Var.a, ts3Var.b);
                return;
        }
    }
}
