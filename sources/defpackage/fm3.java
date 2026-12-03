package defpackage;
public final class fm3 implements Runnable {
    public final byte a;
    public final km3 b;

    public fm3(km3 km3Var, byte b) {
        this.a = b;
        this.b = km3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        km3 km3Var = this.b;
        switch (b) {
            case 0:
                km3Var.X(false);
                return;
            default:
                km3Var.O(true);
                return;
        }
    }
}
