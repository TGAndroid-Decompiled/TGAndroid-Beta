package defpackage;
public final class kr1 implements Runnable {
    public final byte a;
    public final o8 b;

    public kr1(o8 o8Var, byte b) {
        this.a = b;
        this.b = o8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o8 o8Var = this.b;
        switch (b) {
            case 0:
                o8Var.d(true);
                return;
            default:
                o8Var.d(true);
                return;
        }
    }
}
