package defpackage;
public final class um9 implements Runnable {
    public final byte a;
    public final xn9 b;
    public final int c;
    public final int d;

    public um9(xn9 xn9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.b2(this.c, this.d);
                return;
            default:
                this.b.n4(this.c, this.d);
                return;
        }
    }
}
