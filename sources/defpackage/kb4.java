package defpackage;
public final class kb4 implements Runnable {
    public final byte a;
    public final xb4 b;

    public kb4(xb4 xb4Var, byte b) {
        this.a = b;
        this.b = xb4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xb4 xb4Var = this.b;
        switch (b) {
            case 0:
                xb4Var.C();
                return;
            default:
                xb4Var.requestLayout();
                return;
        }
    }
}
