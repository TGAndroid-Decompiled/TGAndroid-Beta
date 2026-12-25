package defpackage;
public final class rd7 implements Runnable {
    public final byte a;
    public final be7 b;

    public rd7(be7 be7Var, byte b) {
        this.a = b;
        this.b = be7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        be7 be7Var = this.b;
        switch (b) {
            case 0:
                be7Var.e();
                return;
            case 1:
                be7.k(be7Var.q, true, true);
                return;
            default:
                be7Var.e();
                return;
        }
    }
}
