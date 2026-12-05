package defpackage;
public final class vf9 {
    public hg9 a;
    public hg9 b;
    public jc6 c;
    public ab4[] d;
    public boolean e;
    public short f;

    public final cq4 a() {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        n4f.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        n4f.a("Must set unregister function", z2);
        if (this.c != null) {
            z3 = true;
        }
        n4f.a("Must set holder", z3);
        hc6 hc6Var = this.c.b;
        n4f.i(hc6Var, "Key must not be null");
        return new cq4(new efd(this, this.c, this.d, this.e, this.f), new wqb(this, hc6Var, (byte) 7), (byte) 22);
    }
}
