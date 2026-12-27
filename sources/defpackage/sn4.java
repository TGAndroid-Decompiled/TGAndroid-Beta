package defpackage;
public final class sn4 implements Runnable {
    public final byte a;
    public final tn4 b;

    public sn4(tn4 tn4Var, byte b) {
        this.a = b;
        this.b = tn4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tn4 tn4Var = this.b;
        switch (b) {
            case 0:
                tn4Var.d();
                return;
            case 1:
                tn4Var.a();
                return;
            default:
                tn4Var.b(tn4Var.H);
                return;
        }
    }
}
