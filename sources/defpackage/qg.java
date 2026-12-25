package defpackage;
public final class qg implements Runnable {
    public final byte a;
    public final hs7 b;

    public qg(hs7 hs7Var, byte b) {
        this.a = b;
        this.b = hs7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hs7 hs7Var = this.b;
        switch (b) {
            case 0:
                hs7Var.p(false);
                return;
            case 1:
                hs7Var.p(false);
                return;
            default:
                hs7Var.p(true);
                return;
        }
    }
}
