package defpackage;
public final class ha2 implements Runnable {
    public final byte a;
    public final nz3 b;

    public ha2(nz3 nz3Var, byte b) {
        this.a = b;
        this.b = nz3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nz3 nz3Var = this.b;
        switch (b) {
            case 0:
                mz3 mz3Var = nz3Var.d;
                mz3Var.requestFocus();
                cm.H3(mz3Var);
                return;
            default:
                cm.w1(nz3Var.d);
                return;
        }
    }
}
