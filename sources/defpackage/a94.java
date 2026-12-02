package defpackage;
public final class a94 {
    public boolean a;
    public tk8 b;
    public int c;
    public boolean d;
    public byte e;

    public a94(tk8 tk8Var) {
        this.b = tk8Var;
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
