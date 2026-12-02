package defpackage;
public final class nm9 implements Runnable {
    public final byte a;
    public final yn9 b;
    public final int c;

    public nm9(yn9 yn9Var, int i, byte b) {
        this.a = b;
        this.b = yn9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                yn9Var.l4(i);
                return;
            case 1:
                yn9Var.k4(i);
                return;
            case 2:
                yn9Var.m4(i);
                return;
            default:
                yn9Var.scrollBy(0, i);
                return;
        }
    }
}
