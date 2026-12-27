package defpackage;
public final class bn4 implements Runnable {
    public final byte a;
    public final zn4 b;

    public bn4(zn4 zn4Var, byte b) {
        this.a = b;
        this.b = zn4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zn4 zn4Var = this.b;
        switch (b) {
            case 0:
                zn4Var.x0();
                return;
            default:
                zn4Var.w0();
                return;
        }
    }
}
