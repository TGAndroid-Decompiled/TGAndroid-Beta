package defpackage;
public final class no0 implements Runnable {
    public final byte a;
    public final cp0 b;

    public no0(cp0 cp0Var, byte b) {
        this.a = b;
        this.b = cp0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cp0 cp0Var = this.b;
        switch (b) {
            case 0:
                cp0Var.a(null);
                return;
            default:
                bm.f3(new no0(cp0Var, (byte) 0));
                return;
        }
    }
}
