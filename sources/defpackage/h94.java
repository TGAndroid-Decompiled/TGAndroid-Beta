package defpackage;
public final class h94 {
    public boolean a;
    public en8 b;
    public int c;
    public boolean d;
    public byte e;

    public h94(en8 en8Var) {
        this.b = en8Var;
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
