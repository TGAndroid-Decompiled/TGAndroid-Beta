package defpackage;
public final class l10 implements Runnable {
    public final byte a;
    public final v10 b;

    public l10(v10 v10Var, byte b) {
        this.a = b;
        this.b = v10Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v10 v10Var = this.b;
        switch (b) {
            case 0:
                v10Var.onBackPressed();
                return;
            default:
                v10Var.W0();
                return;
        }
    }
}
