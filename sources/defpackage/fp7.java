package defpackage;
public final class fp7 implements Runnable {
    public final byte a;
    public final kp7 b;

    public fp7(kp7 kp7Var, byte b) {
        this.a = b;
        this.b = kp7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kp7 kp7Var = this.b;
        switch (b) {
            case 0:
                pm.x1(kp7Var.k1);
                return;
            default:
                pm.J3(kp7Var.l1.getEditText());
                return;
        }
    }
}
