package defpackage;
public final class lp9 implements Runnable {
    public final byte a;
    public final mq9 b;
    public final int c;
    public final int d;

    public lp9(mq9 mq9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = mq9Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.d2(this.c, this.d);
                return;
            default:
                this.b.p4(this.c, this.d);
                return;
        }
    }
}
