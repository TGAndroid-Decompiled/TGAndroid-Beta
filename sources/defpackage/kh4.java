package defpackage;
public final class kh4 implements Runnable {
    public final byte a;
    public final xh4 b;

    public kh4(xh4 xh4Var, byte b) {
        this.a = b;
        this.b = xh4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xh4 xh4Var = this.b;
        switch (b) {
            case 0:
                xh4Var.C();
                return;
            default:
                xh4Var.requestLayout();
                return;
        }
    }
}
