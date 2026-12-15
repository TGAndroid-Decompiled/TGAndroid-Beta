package defpackage;
public final class v94 {
    public boolean a;
    public eo8 b;
    public int c;
    public boolean d;
    public byte e;

    public v94(eo8 eo8Var) {
        this.b = eo8Var;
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
