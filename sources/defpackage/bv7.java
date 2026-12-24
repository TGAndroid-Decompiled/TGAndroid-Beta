package defpackage;
public final class bv7 implements Runnable {
    public final byte a;
    public final dv7 b;

    public bv7(dv7 dv7Var, byte b) {
        this.a = b;
        this.b = dv7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dv7 dv7Var = this.b;
        switch (b) {
            case 0:
                dv7Var.A();
                return;
            case 1:
                dv7Var.a();
                return;
            default:
                dv7Var.p(true);
                return;
        }
    }
}
