package defpackage;
public final class dz6 implements Runnable {
    public final byte a;
    public final uz6 b;

    public dz6(uz6 uz6Var, byte b) {
        this.a = b;
        this.b = uz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uz6 uz6Var = this.b;
        switch (b) {
            case 0:
                uz6Var.m0(new dz6(uz6Var, (byte) 1));
                return;
            default:
                uz6Var.p0();
                return;
        }
    }
}
