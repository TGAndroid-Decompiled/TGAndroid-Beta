package defpackage;
public final class lz8 implements Runnable {
    public final byte a;
    public final oz8 b;

    public lz8(oz8 oz8Var, byte b) {
        this.a = b;
        this.b = oz8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oz8 oz8Var = this.b;
        switch (b) {
            case 0:
                oz8Var.a(true);
                return;
            default:
                oz8Var.d();
                return;
        }
    }
}
