package defpackage;
public final class ri4 implements Runnable {
    public final byte a;
    public final ti4 b;

    public ri4(ti4 ti4Var, byte b) {
        this.a = b;
        this.b = ti4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ti4 ti4Var = this.b;
        switch (b) {
            case 0:
                ti4Var.d();
                return;
            case 1:
                ti4Var.a();
                return;
            default:
                ti4Var.b(ti4Var.E);
                return;
        }
    }
}
