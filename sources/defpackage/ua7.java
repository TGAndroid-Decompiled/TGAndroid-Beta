package defpackage;
public final class ua7 implements Runnable {
    public final byte a;
    public final lb7 b;

    public ua7(lb7 lb7Var, byte b) {
        this.a = b;
        this.b = lb7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lb7 lb7Var = this.b;
        switch (b) {
            case 0:
                lb7Var.m0(new ua7(lb7Var, (byte) 1));
                return;
            default:
                lb7Var.p0();
                return;
        }
    }
}
