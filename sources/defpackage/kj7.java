package defpackage;
public final class kj7 implements Runnable {
    public final byte a;
    public final lj7 b;

    public kj7(lj7 lj7Var, byte b) {
        this.a = b;
        this.b = lj7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                lj7Var.x();
                return;
            default:
                lj7Var.m(true);
                return;
        }
    }
}
