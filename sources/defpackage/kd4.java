package defpackage;
public final class kd4 implements Runnable {
    public final byte a;
    public final xd4 b;

    public kd4(xd4 xd4Var, byte b) {
        this.a = b;
        this.b = xd4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xd4 xd4Var = this.b;
        switch (b) {
            case 0:
                xd4Var.C();
                return;
            default:
                xd4Var.requestLayout();
                return;
        }
    }
}
