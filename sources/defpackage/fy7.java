package defpackage;
public final class fy7 implements Runnable {
    public final byte a;
    public final az7 b;
    public final zr9 c;

    public fy7(az7 az7Var, zr9 zr9Var, byte b) {
        this.a = b;
        this.b = az7Var;
        this.c = zr9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zr9 zr9Var = this.c;
        az7 az7Var = this.b;
        switch (b) {
            case 0:
                az7Var.C0(zr9Var, true);
                return;
            default:
                az7Var.B0(zr9Var);
                return;
        }
    }
}
