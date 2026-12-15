package defpackage;
public final class aa1 implements Runnable {
    public final byte a;
    public final wa1 b;

    public aa1(wa1 wa1Var, byte b) {
        this.a = b;
        this.b = wa1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wa1 wa1Var = this.b;
        switch (b) {
            case 0:
                wa1Var.m0(false);
                return;
            default:
                wa1Var.d0();
                return;
        }
    }
}
