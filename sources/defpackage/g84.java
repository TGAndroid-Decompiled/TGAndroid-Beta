package defpackage;
public final class g84 {
    public boolean a;
    public bk8 b;
    public int c;
    public boolean d;
    public byte e;

    public g84(bk8 bk8Var) {
        this.b = bk8Var;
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
