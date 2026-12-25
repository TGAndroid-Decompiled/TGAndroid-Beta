package defpackage;
public final class ob1 implements Runnable {
    public final byte a;
    public final kc1 b;

    public ob1(kc1 kc1Var, byte b) {
        this.a = b;
        this.b = kc1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kc1 kc1Var = this.b;
        switch (b) {
            case 0:
                kc1Var.s0(false);
                return;
            default:
                kc1Var.j0();
                return;
        }
    }
}
