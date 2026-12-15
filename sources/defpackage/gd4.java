package defpackage;
public final class gd4 implements Runnable {
    public final byte a;
    public final ld4 b;

    public gd4(ld4 ld4Var, byte b) {
        this.a = b;
        this.b = ld4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ld4 ld4Var = this.b;
        switch (b) {
            case 0:
                ld4Var.U = false;
                ld4Var.T = true;
                ld4Var.g();
                return;
            default:
                ld4Var.post(new gd4(ld4Var, (byte) 0));
                return;
        }
    }
}
