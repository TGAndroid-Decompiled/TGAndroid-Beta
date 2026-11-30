package defpackage;
public final class i74 {
    public boolean a;
    public ph8 b;
    public int c;
    public boolean d;
    public byte e;

    public i74(ph8 ph8Var) {
        this.b = ph8Var;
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
