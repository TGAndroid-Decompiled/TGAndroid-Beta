package defpackage;
public final class pf implements Runnable {
    public final byte a;
    public final nl7 b;

    public pf(nl7 nl7Var, byte b) {
        this.a = b;
        this.b = nl7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nl7 nl7Var = this.b;
        switch (b) {
            case 0:
                nl7Var.n(false);
                return;
            case 1:
                nl7Var.n(false);
                return;
            default:
                nl7Var.n(true);
                return;
        }
    }
}
