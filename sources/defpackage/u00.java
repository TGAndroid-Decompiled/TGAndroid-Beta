package defpackage;
public final class u00 implements Runnable {
    public final byte a;
    public final e10 b;

    public u00(e10 e10Var, byte b) {
        this.a = b;
        this.b = e10Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e10 e10Var = this.b;
        switch (b) {
            case 0:
                e10Var.onBackPressed();
                return;
            default:
                e10Var.W0();
                return;
        }
    }
}
