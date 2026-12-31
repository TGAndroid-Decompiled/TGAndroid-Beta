package defpackage;
public final class l84 {
    public boolean a;
    public wk8 b;
    public int c;
    public boolean d;
    public byte e;

    public l84(wk8 wk8Var) {
        this.b = wk8Var;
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
