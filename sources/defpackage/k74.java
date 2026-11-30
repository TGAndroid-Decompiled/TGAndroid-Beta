package defpackage;
public final class k74 {
    public boolean a;
    public xi8 b;
    public int c;
    public boolean d;
    public byte e;

    public k74(xi8 xi8Var) {
        this.b = xi8Var;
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
