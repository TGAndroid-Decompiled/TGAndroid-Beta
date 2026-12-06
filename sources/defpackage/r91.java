package defpackage;
public final class r91 implements Runnable {
    public final byte a;
    public final oa1 b;

    public r91(oa1 oa1Var, byte b) {
        this.a = b;
        this.b = oa1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oa1 oa1Var = this.b;
        switch (b) {
            case 0:
                oa1Var.l0(false);
                return;
            default:
                oa1Var.c0();
                return;
        }
    }
}
