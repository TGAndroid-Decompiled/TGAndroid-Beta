package defpackage;
public final class tc7 implements Runnable {
    public final byte a;
    public final cd7 b;

    public tc7(cd7 cd7Var, byte b) {
        this.a = b;
        this.b = cd7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cd7 cd7Var = this.b;
        switch (b) {
            case 0:
                cd7Var.e();
                return;
            case 1:
                cd7.k(cd7Var.q, true, true);
                return;
            default:
                cd7Var.e();
                return;
        }
    }
}
