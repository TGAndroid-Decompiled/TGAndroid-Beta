package defpackage;
public final class qf1 implements Runnable {
    public final byte a;
    public final rf1 b;

    public qf1(rf1 rf1Var, byte b) {
        this.a = b;
        this.b = rf1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rf1 rf1Var = this.b;
        switch (b) {
            case 0:
                n51 n51Var = rf1Var.a;
                if (n51Var != null) {
                    n51Var.d.requestFocus();
                    am.H3(rf1Var.a.d);
                    return;
                }
                return;
            default:
                rf1Var.a0();
                return;
        }
    }
}
