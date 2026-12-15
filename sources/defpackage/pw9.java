package defpackage;
public final class pw9 implements Runnable {
    public final byte a;
    public final sw9 b;

    public pw9(sw9 sw9Var, byte b) {
        this.a = b;
        this.b = sw9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sw9 sw9Var = this.b;
        switch (b) {
            case 0:
                if (sw9Var.W != 0) {
                    sw9Var.V = true;
                    return;
                }
                return;
            default:
                sw9Var.c();
                return;
        }
    }
}
