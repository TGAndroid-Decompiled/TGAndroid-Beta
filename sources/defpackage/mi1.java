package defpackage;
public final class mi1 implements Runnable {
    public final byte a;
    public final hj1 b;

    public mi1(hj1 hj1Var, byte b) {
        this.a = b;
        this.b = hj1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hj1 hj1Var = this.b;
        switch (b) {
            case 0:
                hj1Var.getClass();
                lu2.u(null, 2131752218, m41.b0(hj1Var), 2131624000, 36);
                return;
            default:
                hj1Var.Y0();
                return;
        }
    }
}
