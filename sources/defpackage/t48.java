package defpackage;
public final class t48 implements Runnable {
    public final byte a;
    public final o58 b;
    public final ky9 c;

    public t48(o58 o58Var, ky9 ky9Var, byte b) {
        this.a = b;
        this.b = o58Var;
        this.c = ky9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ky9 ky9Var = this.c;
        o58 o58Var = this.b;
        switch (b) {
            case 0:
                o58Var.x0(ky9Var, true);
                return;
            default:
                o58Var.v0(ky9Var);
                return;
        }
    }
}
