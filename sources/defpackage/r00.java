package defpackage;
public final class r00 implements Runnable {
    public final byte a;
    public final a10 b;

    public r00(a10 a10Var, byte b) {
        this.a = b;
        this.b = a10Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a10 a10Var = this.b;
        switch (b) {
            case 0:
                a10Var.onBackPressed();
                return;
            default:
                a10Var.W0();
                return;
        }
    }
}
