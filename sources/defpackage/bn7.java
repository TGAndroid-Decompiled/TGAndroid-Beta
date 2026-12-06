package defpackage;
public final class bn7 implements Runnable {
    public final byte a;
    public final in7 b;

    public bn7(in7 in7Var, byte b) {
        this.a = b;
        this.b = in7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        in7 in7Var = this.b;
        switch (b) {
            case 0:
                in7Var.dismiss();
                return;
            case 1:
                in7Var.W0(true, false);
                return;
            default:
                in7Var.W0(true, false);
                return;
        }
    }
}
