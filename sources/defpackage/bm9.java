package defpackage;
public final class bm9 implements Runnable {
    public final byte a;
    public final en9 b;
    public final int c;
    public final int d;

    public bm9(en9 en9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = en9Var;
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
