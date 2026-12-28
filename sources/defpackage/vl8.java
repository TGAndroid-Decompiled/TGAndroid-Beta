package defpackage;
public final class vl8 implements Runnable {
    public final byte a;
    public final zl8 b;

    public vl8(zl8 zl8Var, byte b) {
        this.a = b;
        this.b = zl8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zl8 zl8Var = this.b;
        switch (b) {
            case 0:
                zl8Var.c();
                return;
            default:
                zl8Var.e();
                return;
        }
    }
}
