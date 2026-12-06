package defpackage;
public final class ii1 implements Runnable {
    public final byte a;
    public final dj1 b;

    public ii1(dj1 dj1Var, byte b) {
        this.a = b;
        this.b = dj1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dj1 dj1Var = this.b;
        switch (b) {
            case 0:
                dj1Var.getClass();
                gu2.u(null, 2131752218, h41.b0(dj1Var), 2131624000, 36);
                return;
            default:
                dj1Var.Y0();
                return;
        }
    }
}
