package defpackage;
public final class n27 implements Runnable {
    public final byte a;
    public final e37 b;

    public n27(e37 e37Var, byte b) {
        this.a = b;
        this.b = e37Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e37 e37Var = this.b;
        switch (b) {
            case 0:
                e37Var.m0(new n27(e37Var, (byte) 1));
                return;
            default:
                e37Var.p0();
                return;
        }
    }
}
