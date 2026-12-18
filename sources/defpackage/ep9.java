package defpackage;
public final class ep9 {
    public qp9 a;
    public qp9 b;
    public xj6 c;
    public lf4[] d;
    public boolean e;
    public short f;

    public final bb4 a() {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        mif.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        mif.a("Must set unregister function", z2);
        if (this.c == null) {
            z3 = false;
        }
        mif.a("Must set holder", z3);
        vj6 vj6Var = this.c.b;
        mif.i(vj6Var, "Key must not be null");
        return new bb4(new osd(this, this.c, this.d, this.e, this.f), new hsa(this, vj6Var, false, (byte) 12), (byte) 25);
    }
}
