package defpackage;
public final class f84 {
    public boolean a;
    public zj8 b;
    public int c;
    public boolean d;
    public byte e;

    public f84(zj8 zj8Var) {
        this.b = zj8Var;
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
