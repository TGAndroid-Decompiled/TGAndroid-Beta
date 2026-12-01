package defpackage;
public final class fm9 implements Runnable {
    public final byte a;
    public final in9 b;
    public final int c;
    public final int d;

    public fm9(in9 in9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = in9Var;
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
