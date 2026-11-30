package defpackage;
public final class uj9 implements Runnable {
    public final byte a;
    public final xk9 b;
    public final int c;
    public final int d;

    public uj9(xk9 xk9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = xk9Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.X1(this.c, this.d);
                return;
            default:
                this.b.j4(this.c, this.d);
                return;
        }
    }
}
