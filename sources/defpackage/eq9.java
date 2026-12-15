package defpackage;
public final class eq9 implements Runnable {
    public final byte a;
    public final gr9 b;
    public final int c;
    public final int d;

    public eq9(gr9 gr9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = gr9Var;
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
