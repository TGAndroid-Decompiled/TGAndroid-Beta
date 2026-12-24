package defpackage;
public final class my4 implements Runnable {
    public final byte a;
    public final py4 b;

    public my4(py4 py4Var, byte b) {
        this.a = b;
        this.b = py4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        py4 py4Var = this.b;
        switch (b) {
            case 0:
                py4Var.dismiss();
                return;
            default:
                py4Var.A0();
                return;
        }
    }
}
