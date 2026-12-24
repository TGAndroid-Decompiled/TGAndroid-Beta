package defpackage;
public final class gs9 implements Runnable {
    public final byte a;
    public final ht9 b;
    public final int c;
    public final int d;

    public gs9(ht9 ht9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = ht9Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.c2(this.c, this.d);
                return;
            default:
                this.b.o4(this.c, this.d);
                return;
        }
    }
}
