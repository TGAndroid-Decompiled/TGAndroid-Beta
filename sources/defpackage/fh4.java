package defpackage;
public final class fh4 implements Runnable {
    public final byte a;
    public final yh4 b;

    public fh4(yh4 yh4Var, byte b) {
        this.a = b;
        this.b = yh4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yh4 yh4Var = this.b;
        switch (b) {
            case 0:
                yh4Var.w0();
                return;
            default:
                yh4Var.v0();
                return;
        }
    }
}
