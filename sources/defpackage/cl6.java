package defpackage;
public final class cl6 implements Runnable {
    public final byte a;
    public final ol3 b;

    public cl6(ol3 ol3Var, byte b) {
        this.a = b;
        this.b = ol3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ol3 ol3Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new cl6(ol3Var, (byte) 1));
                return;
            default:
                ol3Var.a("CANCELLED");
                return;
        }
    }
}
