package defpackage;
public final class rg implements Runnable {
    public final byte a;
    public final tm7 b;

    public rg(tm7 tm7Var, byte b) {
        this.a = b;
        this.b = tm7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tm7 tm7Var = this.b;
        switch (b) {
            case 0:
                tm7Var.n(false);
                return;
            case 1:
                tm7Var.n(false);
                return;
            default:
                tm7Var.n(true);
                return;
        }
    }
}
