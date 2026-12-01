package defpackage;
public final class ll3 implements Runnable {
    public final byte a;
    public final ql3 b;

    public ll3(ql3 ql3Var, byte b) {
        this.a = b;
        this.b = ql3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ql3 ql3Var = this.b;
        switch (b) {
            case 0:
                ql3Var.X(false);
                return;
            default:
                ql3Var.O(true);
                return;
        }
    }
}
