package defpackage;
public final class gi9 {
    public si9 a;
    public si9 b;
    public re6 c;
    public yb4[] d;
    public boolean e;
    public short f;

    public final rq4 a() {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        l7f.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        l7f.a("Must set unregister function", z2);
        if (this.c == null) {
            z3 = false;
        }
        l7f.a("Must set holder", z3);
        pe6 pe6Var = this.c.b;
        l7f.i(pe6Var, "Key must not be null");
        return new rq4(new zhd(this, this.c, this.d, this.e, this.f), new fza(this, pe6Var, false, (byte) 10), (byte) 20);
    }
}
