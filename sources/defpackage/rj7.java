package defpackage;
public final class rj7 implements Runnable {
    public final byte a;
    public final zj7 b;

    public rj7(zj7 zj7Var, byte b) {
        this.a = b;
        this.b = zj7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zj7 zj7Var = this.b;
        switch (b) {
            case 0:
                zj7Var.dismiss();
                return;
            case 1:
                zj7Var.c1(true, false);
                return;
            default:
                zj7Var.c1(true, false);
                return;
        }
    }
}
