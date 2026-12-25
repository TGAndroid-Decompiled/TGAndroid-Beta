package defpackage;
public final class fe4 {
    public boolean a;
    public nv8 b;
    public int c;
    public boolean d;
    public byte e;

    public fe4(nv8 nv8Var) {
        this.b = nv8Var;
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
