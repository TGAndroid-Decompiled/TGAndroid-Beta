package defpackage;
public final class a77 implements Runnable {
    public final byte a;
    public final j77 b;

    public a77(j77 j77Var, byte b) {
        this.a = b;
        this.b = j77Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j77 j77Var = this.b;
        switch (b) {
            case 0:
                j77Var.e();
                return;
            case 1:
                j77.k(j77Var.q, true, true);
                return;
            default:
                j77Var.e();
                return;
        }
    }
}
