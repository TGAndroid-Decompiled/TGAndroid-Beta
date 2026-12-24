package defpackage;
public final class he4 {
    public boolean a;
    public nw8 b;
    public int c;
    public boolean d;
    public byte e;

    public he4(nw8 nw8Var) {
        this.b = nw8Var;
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
