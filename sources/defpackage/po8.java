package defpackage;
public final class po8 implements Runnable {
    public final byte a;
    public final so8 b;

    public po8(so8 so8Var, byte b) {
        this.a = b;
        this.b = so8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        so8 so8Var = this.b;
        switch (b) {
            case 0:
                so8Var.a(true);
                return;
            default:
                so8Var.d();
                return;
        }
    }
}
