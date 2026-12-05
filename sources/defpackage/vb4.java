package defpackage;
public final class vb4 implements Runnable {
    public final byte a;
    public final ic4 b;

    public vb4(ic4 ic4Var, byte b) {
        this.a = b;
        this.b = ic4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ic4 ic4Var = this.b;
        switch (b) {
            case 0:
                ic4Var.C();
                return;
            default:
                ic4Var.requestLayout();
                return;
        }
    }
}
