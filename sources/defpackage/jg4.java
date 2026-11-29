package defpackage;
public final class jg4 implements Runnable {
    public final byte a;
    public final lg4 b;

    public jg4(lg4 lg4Var, byte b) {
        this.a = b;
        this.b = lg4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lg4 lg4Var = this.b;
        switch (b) {
            case 0:
                lg4Var.d();
                return;
            case 1:
                lg4Var.a();
                return;
            default:
                lg4Var.b(lg4Var.E);
                return;
        }
    }
}
