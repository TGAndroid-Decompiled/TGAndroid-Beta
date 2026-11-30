package defpackage;
public final class tk7 implements Runnable {
    public final byte a;
    public final bl7 b;

    public tk7(bl7 bl7Var, byte b) {
        this.a = b;
        this.b = bl7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bl7 bl7Var = this.b;
        switch (b) {
            case 0:
                bl7Var.dismiss();
                return;
            case 1:
                bl7Var.c1(true, false);
                return;
            default:
                bl7Var.c1(true, false);
                return;
        }
    }
}
