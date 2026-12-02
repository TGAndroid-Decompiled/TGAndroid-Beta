package defpackage;
public final class tz implements Runnable {
    public final byte a;
    public final d00 b;

    public tz(d00 d00Var, byte b) {
        this.a = b;
        this.b = d00Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d00 d00Var = this.b;
        switch (b) {
            case 0:
                d00Var.onBackPressed();
                return;
            default:
                d00Var.V0();
                return;
        }
    }
}
