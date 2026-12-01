package defpackage;
public final class cb4 implements Runnable {
    public final byte a;
    public final mb4 b;

    public cb4(mb4 mb4Var, byte b) {
        this.a = b;
        this.b = mb4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mb4 mb4Var = this.b;
        switch (b) {
            case 0:
                mb4Var.s();
                return;
            default:
                mb4Var.requestLayout();
                return;
        }
    }
}
