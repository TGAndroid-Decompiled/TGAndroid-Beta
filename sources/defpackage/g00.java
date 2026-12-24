package defpackage;
public final class g00 implements Runnable {
    public final byte a;
    public final q00 b;

    public g00(q00 q00Var, byte b) {
        this.a = b;
        this.b = q00Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q00 q00Var = this.b;
        switch (b) {
            case 0:
                q00Var.onBackPressed();
                return;
            default:
                q00Var.W0();
                return;
        }
    }
}
