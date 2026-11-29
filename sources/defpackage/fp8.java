package defpackage;
public final class fp8 implements Runnable {
    public final byte a;
    public final kp8 b;

    public fp8(kp8 kp8Var, byte b) {
        this.a = b;
        this.b = kp8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kp8 kp8Var = this.b;
        switch (b) {
            case 0:
                kl2 kl2Var = kp8Var.h;
                if (kl2Var != null) {
                    kl2Var.close();
                    return;
                }
                return;
            default:
                kp8Var.a();
                return;
        }
    }
}
