package defpackage;
public final class e92 implements Runnable {
    public final byte a;
    public final jw3 b;

    public e92(jw3 jw3Var, byte b) {
        this.a = b;
        this.b = jw3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jw3 jw3Var = this.b;
        switch (b) {
            case 0:
                iw3 iw3Var = jw3Var.d;
                iw3Var.requestFocus();
                am.H3(iw3Var);
                return;
            default:
                am.w1(jw3Var.d);
                return;
        }
    }
}
