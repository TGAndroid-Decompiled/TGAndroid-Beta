package defpackage;
public final class ni1 implements Runnable {
    public final byte a;
    public final jj1 b;

    public ni1(jj1 jj1Var, byte b) {
        this.a = b;
        this.b = jj1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jj1 jj1Var = this.b;
        switch (b) {
            case 0:
                jj1Var.getClass();
                du2.v(null, 2131752184, u41.b0(jj1Var), 2131624000, 36);
                return;
            default:
                jj1Var.g1();
                return;
        }
    }
}
