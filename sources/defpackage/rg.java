package defpackage;
public final class rg implements Runnable {
    public final byte a;
    public final ol7 b;

    public rg(ol7 ol7Var, byte b) {
        this.a = b;
        this.b = ol7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ol7 ol7Var = this.b;
        switch (b) {
            case 0:
                ol7Var.n(false);
                return;
            case 1:
                ol7Var.n(false);
                return;
            default:
                ol7Var.n(true);
                return;
        }
    }
}
