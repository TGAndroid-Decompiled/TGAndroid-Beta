package defpackage;
public final class hc2 implements Runnable {
    public final byte a;
    public final ic2 b;

    public hc2(ic2 ic2Var, byte b) {
        this.a = b;
        this.b = ic2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ic2 ic2Var = this.b;
        switch (b) {
            case 0:
                ic2Var.y.d.Q = false;
                return;
            default:
                ic2Var.y.d.Q = false;
                return;
        }
    }
}
