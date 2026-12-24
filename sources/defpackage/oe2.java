package defpackage;
public final class oe2 implements Runnable {
    public final byte a;
    public final pe2 b;

    public oe2(pe2 pe2Var, byte b) {
        this.a = b;
        this.b = pe2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pe2 pe2Var = this.b;
        switch (b) {
            case 0:
                pe2Var.y.d.T = false;
                return;
            default:
                pe2Var.y.d.T = false;
                return;
        }
    }
}
