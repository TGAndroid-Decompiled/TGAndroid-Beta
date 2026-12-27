package defpackage;
public final class bb7 implements Runnable {
    public final byte a;
    public final sb7 b;

    public bb7(sb7 sb7Var, byte b) {
        this.a = b;
        this.b = sb7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sb7 sb7Var = this.b;
        switch (b) {
            case 0:
                sb7Var.m0(new bb7(sb7Var, (byte) 1));
                return;
            default:
                sb7Var.p0();
                return;
        }
    }
}
