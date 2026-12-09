package defpackage;
public final class kr8 implements Runnable {
    public final byte a;
    public final nr8 b;

    public kr8(nr8 nr8Var, byte b) {
        this.a = b;
        this.b = nr8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nr8 nr8Var = this.b;
        switch (b) {
            case 0:
                nr8Var.a(true);
                return;
            default:
                nr8Var.d();
                return;
        }
    }
}
