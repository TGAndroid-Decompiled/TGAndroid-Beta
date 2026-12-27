package defpackage;
public final class j10 implements Runnable {
    public final byte a;
    public final t10 b;

    public j10(t10 t10Var, byte b) {
        this.a = b;
        this.b = t10Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t10 t10Var = this.b;
        switch (b) {
            case 0:
                t10Var.onBackPressed();
                return;
            default:
                t10Var.W0();
                return;
        }
    }
}
