package defpackage;
public final class ic2 implements Runnable {
    public final byte a;
    public final kc2 b;

    public ic2(kc2 kc2Var, byte b) {
        this.a = b;
        this.b = kc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kc2 kc2Var = this.b;
        switch (b) {
            case 0:
                kc2Var.y.d.Q = false;
                return;
            default:
                kc2Var.y.d.Q = false;
                return;
        }
    }
}
