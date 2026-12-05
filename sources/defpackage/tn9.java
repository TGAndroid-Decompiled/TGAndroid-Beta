package defpackage;
public final class tn9 implements Runnable {
    public final byte a;
    public final dp9 b;
    public final int c;

    public tn9(dp9 dp9Var, int i, byte b) {
        this.a = b;
        this.b = dp9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        dp9 dp9Var = this.b;
        switch (b) {
            case 0:
                dp9Var.k4(i);
                return;
            case 1:
                dp9Var.j4(i);
                return;
            case 2:
                dp9Var.l4(i);
                return;
            default:
                dp9Var.scrollBy(0, i);
                return;
        }
    }
}
