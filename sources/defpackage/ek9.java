package defpackage;
public final class ek9 implements Runnable {
    public final byte a;
    public final hl9 b;
    public final int c;
    public final int d;

    public ek9(hl9 hl9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = hl9Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.W1(this.c, this.d);
                return;
            default:
                this.b.i4(this.c, this.d);
                return;
        }
    }
}
