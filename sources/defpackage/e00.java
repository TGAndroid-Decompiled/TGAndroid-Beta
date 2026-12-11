package defpackage;
public final class e00 implements Runnable {
    public final byte a;
    public final o00 b;

    public e00(o00 o00Var, byte b) {
        this.a = b;
        this.b = o00Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o00 o00Var = this.b;
        switch (b) {
            case 0:
                o00Var.onBackPressed();
                return;
            default:
                o00Var.V0();
                return;
        }
    }
}
