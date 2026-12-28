package defpackage;
public final class pw5 implements Runnable {
    public final byte a;
    public final rw5 b;
    public final ca8 c;

    public pw5(rw5 rw5Var, ca8 ca8Var, byte b) {
        this.a = b;
        this.b = rw5Var;
        this.c = ca8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ca8 ca8Var = this.c;
        rw5 rw5Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new pw5(rw5Var, ca8Var, (byte) 1));
                return;
            default:
                rw5Var.i = ca8Var.a;
                return;
        }
    }
}
