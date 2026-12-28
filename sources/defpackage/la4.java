package defpackage;
public final class la4 {
    public boolean a;
    public yn8 b;
    public int c;
    public boolean d;
    public byte e;

    public la4(yn8 yn8Var) {
        this.b = yn8Var;
    }

    public final void a(int i) {
        boolean z;
        boolean z2 = this.a;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        this.a = z2 | z;
        this.c += i;
    }
}
