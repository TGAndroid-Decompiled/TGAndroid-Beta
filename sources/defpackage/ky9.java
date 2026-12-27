package defpackage;
public final class ky9 implements Runnable {
    public final byte a;
    public final uz9 b;
    public final int c;

    public ky9(uz9 uz9Var, int i, byte b) {
        this.a = b;
        this.b = uz9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        uz9 uz9Var = this.b;
        switch (b) {
            case 0:
                uz9Var.n4(i);
                return;
            case 1:
                uz9Var.m4(i);
                return;
            case 2:
                uz9Var.o4(i);
                return;
            default:
                uz9Var.scrollBy(0, i);
                return;
        }
    }
}
