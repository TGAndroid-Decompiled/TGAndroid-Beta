package defpackage;
public final class ei9 implements Runnable {
    public final byte a;
    public final hi9 b;

    public ei9(hi9 hi9Var, byte b) {
        this.a = b;
        this.b = hi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hi9 hi9Var = this.b;
        switch (b) {
            case 0:
                hi9Var.T0();
                return;
            default:
                hi9Var.Z1.O(true);
                gl.e3(new ei9(hi9Var, (byte) 0), 150L);
                return;
        }
    }
}
