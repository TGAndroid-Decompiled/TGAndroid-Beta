package defpackage;
public final class qe9 {
    public cf9 a;
    public cf9 b;
    public zb6 c;
    public bb4[] d;
    public boolean e;
    public short f;

    public final up4 a() {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        u2f.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        u2f.a("Must set unregister function", z2);
        if (this.c != null) {
            z3 = true;
        }
        u2f.a("Must set holder", z3);
        xb6 xb6Var = this.c.b;
        u2f.i(xb6Var, "Key must not be null");
        return new up4(new pdd(this, this.c, this.d, this.e, this.f), new jpb(this, xb6Var, (byte) 7), (byte) 22);
    }
}
