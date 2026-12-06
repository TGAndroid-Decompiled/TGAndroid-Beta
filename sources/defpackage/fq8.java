package defpackage;
public final class fq8 implements Runnable {
    public final byte a;
    public final iq8 b;

    public fq8(iq8 iq8Var, byte b) {
        this.a = b;
        this.b = iq8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iq8 iq8Var = this.b;
        switch (b) {
            case 0:
                iq8Var.a(true);
                return;
            default:
                iq8Var.d();
                return;
        }
    }
}
