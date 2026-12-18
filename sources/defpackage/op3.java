package defpackage;
public final class op3 implements Runnable {
    public final byte a;
    public final tp3 b;

    public op3(tp3 tp3Var, byte b) {
        this.a = b;
        this.b = tp3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tp3 tp3Var = this.b;
        switch (b) {
            case 0:
                tp3Var.X(false);
                return;
            default:
                tp3Var.O(true);
                return;
        }
    }
}
