package defpackage;
public final class vo0 implements Runnable {
    public final byte a;
    public final kp0 b;

    public vo0(kp0 kp0Var, byte b) {
        this.a = b;
        this.b = kp0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kp0 kp0Var = this.b;
        switch (b) {
            case 0:
                kp0Var.a(null);
                return;
            default:
                pm.h3(new vo0(kp0Var, (byte) 0));
                return;
        }
    }
}
