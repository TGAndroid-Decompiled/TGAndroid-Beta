package defpackage;
public final class np7 implements Runnable {
    public final byte a;
    public final up7 b;

    public np7(up7 up7Var, byte b) {
        this.a = b;
        this.b = up7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        up7 up7Var = this.b;
        switch (b) {
            case 0:
                pl.v1(up7Var.h1);
                return;
            default:
                pl.G3(up7Var.i1.getEditText());
                return;
        }
    }
}
