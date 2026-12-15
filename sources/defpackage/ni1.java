package defpackage;
public final class ni1 implements Runnable {
    public final byte a;
    public final ij1 b;

    public ni1(ij1 ij1Var, byte b) {
        this.a = b;
        this.b = ij1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ij1 ij1Var = this.b;
        switch (b) {
            case 0:
                ij1Var.getClass();
                zu2.u(null, 2131752219, m41.b0(ij1Var), 2131624000, 36);
                return;
            default:
                ij1Var.Z0();
                return;
        }
    }
}
