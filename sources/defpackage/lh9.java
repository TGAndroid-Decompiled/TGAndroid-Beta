package defpackage;
public final class lh9 {
    public xh9 a;
    public xh9 b;
    public ve6 c;
    public sc4[] d;
    public boolean e;
    public short f;

    public final dy3 a() {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        dvh.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        dvh.a("Must set unregister function", z2);
        if (this.c != null) {
            z3 = true;
        }
        dvh.a("Must set holder", z3);
        te6 te6Var = this.c.b;
        dvh.i(te6Var, "Key must not be null");
        return new dy3(new r4g(this, this.c, this.d, this.e, this.f), new ck9(this, te6Var, (byte) 17), (byte) 29);
    }
}
