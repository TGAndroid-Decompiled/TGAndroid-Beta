package defpackage;
public final class gs5 implements Runnable {
    public final byte a;
    public final hs5 b;

    public gs5(hs5 hs5Var, byte b) {
        this.a = b;
        this.b = hs5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hs5 hs5Var = this.b;
        switch (b) {
            case 0:
                hs5Var.e.Q(true);
                return;
            default:
                hs5Var.e.Q(true);
                return;
        }
    }
}
