package defpackage;
public final class f37 implements Runnable {
    public final byte a;
    public final w37 b;

    public f37(w37 w37Var, byte b) {
        this.a = b;
        this.b = w37Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w37 w37Var = this.b;
        switch (b) {
            case 0:
                w37Var.m0(new f37(w37Var, (byte) 1));
                return;
            default:
                w37Var.p0();
                return;
        }
    }
}
