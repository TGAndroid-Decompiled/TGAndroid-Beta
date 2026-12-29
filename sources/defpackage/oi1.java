package defpackage;
public final class oi1 implements Runnable {
    public final byte a;
    public final kj1 b;

    public oi1(kj1 kj1Var, byte b) {
        this.a = b;
        this.b = kj1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kj1 kj1Var = this.b;
        switch (b) {
            case 0:
                kj1Var.getClass();
                eu2.v(null, 2131752184, v41.b0(kj1Var), 2131624000, 36);
                return;
            default:
                kj1Var.g1();
                return;
        }
    }
}
