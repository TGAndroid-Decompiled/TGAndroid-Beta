package defpackage;
public final class tn3 implements Runnable {
    public final byte a;
    public final xn3 b;
    public final int c;

    public tn3(xn3 xn3Var, int i, byte b) {
        this.a = b;
        this.b = xn3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                xn3 xn3Var = this.b;
                xn3Var.postOnAnimation(new tn3(xn3Var, this.c, (byte) 1));
                return;
            default:
                xn3 xn3Var2 = this.b;
                int i = this.c;
                if (xn3Var2.e && !xn3Var2.r && i == xn3Var2.F) {
                    xn3Var2.y = true;
                    xn3Var2.requestRender();
                    return;
                }
                return;
        }
    }
}
