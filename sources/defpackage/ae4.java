package defpackage;
public final class ae4 {
    public boolean a;
    public iw8 b;
    public int c;
    public boolean d;
    public byte e;

    public ae4(iw8 iw8Var) {
        this.b = iw8Var;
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
