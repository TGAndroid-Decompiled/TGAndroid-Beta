package defpackage;
public final class qx9 implements Runnable {
    public final byte a;
    public final az9 b;
    public final int c;

    public qx9(az9 az9Var, int i, byte b) {
        this.a = b;
        this.b = az9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        az9 az9Var = this.b;
        switch (b) {
            case 0:
                az9Var.n4(i);
                return;
            case 1:
                az9Var.m4(i);
                return;
            case 2:
                az9Var.o4(i);
                return;
            default:
                az9Var.scrollBy(0, i);
                return;
        }
    }
}
