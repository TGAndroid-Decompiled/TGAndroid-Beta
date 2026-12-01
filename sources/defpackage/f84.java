package defpackage;
public final class f84 {
    public boolean a;
    public dk8 b;
    public int c;
    public boolean d;
    public byte e;

    public f84(dk8 dk8Var) {
        this.b = dk8Var;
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
