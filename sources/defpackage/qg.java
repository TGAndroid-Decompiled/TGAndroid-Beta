package defpackage;
public final class qg implements Runnable {
    public final byte a;
    public final vs7 b;

    public qg(vs7 vs7Var, byte b) {
        this.a = b;
        this.b = vs7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vs7 vs7Var = this.b;
        switch (b) {
            case 0:
                vs7Var.p(false);
                return;
            case 1:
                vs7Var.p(false);
                return;
            default:
                vs7Var.p(true);
                return;
        }
    }
}
