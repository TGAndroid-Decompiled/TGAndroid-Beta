package defpackage;
public final class i94 {
    public boolean a;
    public on8 b;
    public int c;
    public boolean d;
    public byte e;

    public i94(on8 on8Var) {
        this.b = on8Var;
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
