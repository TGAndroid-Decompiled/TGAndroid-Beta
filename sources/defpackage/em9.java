package defpackage;
public final class em9 implements Runnable {
    public final byte a;
    public final hn9 b;
    public final int c;
    public final int d;

    public em9(hn9 hn9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = hn9Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.a2(this.c, this.d);
                return;
            default:
                this.b.m4(this.c, this.d);
                return;
        }
    }
}
