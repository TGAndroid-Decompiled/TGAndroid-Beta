package defpackage;
public final class ul7 implements Runnable {
    public final byte a;
    public final bm7 b;

    public ul7(bm7 bm7Var, byte b) {
        this.a = b;
        this.b = bm7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bm7 bm7Var = this.b;
        switch (b) {
            case 0:
                bm7Var.dismiss();
                return;
            case 1:
                bm7Var.W0(true, false);
                return;
            default:
                bm7Var.W0(true, false);
                return;
        }
    }
}
