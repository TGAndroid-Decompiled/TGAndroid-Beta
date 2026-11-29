package defpackage;
public final class o91 implements Runnable {
    public final byte a;
    public final ka1 b;

    public o91(ka1 ka1Var, byte b) {
        this.a = b;
        this.b = ka1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ka1 ka1Var = this.b;
        switch (b) {
            case 0:
                ka1Var.l0(false);
                return;
            default:
                ka1Var.c0();
                return;
        }
    }
}
