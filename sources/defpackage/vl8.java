package defpackage;
public final class vl8 implements Runnable {
    public final byte a;
    public final yl8 b;

    public vl8(yl8 yl8Var, byte b) {
        this.a = b;
        this.b = yl8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yl8 yl8Var = this.b;
        switch (b) {
            case 0:
                yl8Var.a(true);
                return;
            default:
                yl8Var.d();
                return;
        }
    }
}
