package defpackage;
public final class ma4 {
    public boolean a;
    public qp8 b;
    public int c;
    public boolean d;
    public byte e;

    public ma4(qp8 qp8Var) {
        this.b = qp8Var;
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
