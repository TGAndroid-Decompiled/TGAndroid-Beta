package defpackage;
public final class f00 implements Runnable {
    public final byte a;
    public final p00 b;

    public f00(p00 p00Var, byte b) {
        this.a = b;
        this.b = p00Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p00 p00Var = this.b;
        switch (b) {
            case 0:
                p00Var.onBackPressed();
                return;
            default:
                p00Var.V0();
                return;
        }
    }
}
