package defpackage;
public final class jj4 implements Runnable {
    public final byte a;
    public final hk4 b;

    public jj4(hk4 hk4Var, byte b) {
        this.a = b;
        this.b = hk4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hk4 hk4Var = this.b;
        switch (b) {
            case 0:
                hk4Var.x0();
                return;
            default:
                hk4Var.w0();
                return;
        }
    }
}
