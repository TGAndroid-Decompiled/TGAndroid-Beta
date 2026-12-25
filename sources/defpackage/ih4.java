package defpackage;
public final class ih4 implements Runnable {
    public final byte a;
    public final vh4 b;

    public ih4(vh4 vh4Var, byte b) {
        this.a = b;
        this.b = vh4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vh4 vh4Var = this.b;
        switch (b) {
            case 0:
                vh4Var.C();
                return;
            default:
                vh4Var.requestLayout();
                return;
        }
    }
}
