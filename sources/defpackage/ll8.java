package defpackage;
public final class ll8 implements Runnable {
    public final byte a;
    public final ol8 b;

    public ll8(ol8 ol8Var, byte b) {
        this.a = b;
        this.b = ol8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ol8 ol8Var = this.b;
        switch (b) {
            case 0:
                ol8Var.a(true);
                return;
            default:
                ol8Var.d();
                return;
        }
    }
}
