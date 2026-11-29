package defpackage;
public final class c84 {
    public boolean a;
    public yh8 b;
    public int c;
    public boolean d;
    public byte e;

    public c84(yh8 yh8Var) {
        this.b = yh8Var;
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
