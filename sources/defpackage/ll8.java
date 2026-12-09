package defpackage;
public final class ll8 implements Runnable {
    public final byte a;
    public final pl8 b;

    public ll8(pl8 pl8Var, byte b) {
        this.a = b;
        this.b = pl8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pl8 pl8Var = this.b;
        switch (b) {
            case 0:
                pl8Var.d();
                return;
            default:
                pl8Var.f();
                return;
        }
    }
}
