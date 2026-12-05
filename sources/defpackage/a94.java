package defpackage;
public final class a94 {
    public boolean a;
    public am8 b;
    public int c;
    public boolean d;
    public byte e;

    public a94(am8 am8Var) {
        this.b = am8Var;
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
