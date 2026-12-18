package defpackage;
public final class rb1 implements Runnable {
    public final byte a;
    public final tb1 b;

    public rb1(tb1 tb1Var, byte b) {
        this.a = b;
        this.b = tb1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tb1 tb1Var = this.b;
        switch (b) {
            case 0:
                tb1Var.x = false;
                tb1Var.c();
                return;
            default:
                tb1Var.a.setVisibility(4);
                return;
        }
    }
}
