package defpackage;
public final class ni0 implements Runnable {
    public final byte a;
    public final pi0 b;

    public ni0(pi0 pi0Var, byte b) {
        this.a = b;
        this.b = pi0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pi0 pi0Var = this.b;
        switch (b) {
            case 0:
                pi0Var.a(null, false);
                return;
            default:
                pi0Var.b(true);
                return;
        }
    }
}
